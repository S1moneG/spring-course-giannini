package com.tasgroup.spring_course;

import com.tasgroup.spring_course.client.AddressClient;
import com.tasgroup.spring_course.client.model.AddressResponse;
import com.tasgroup.spring_course.exception.MyAppException;
import com.tasgroup.spring_course.service.AddressClientService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.mock.http.client.MockClientHttpResponse;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.*;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;

@ExtendWith(MockitoExtension.class)
public class AddressClientTest {
    private AddressClient addressClient;

    private MockRestServiceServer mockServer;

    @InjectMocks
    private AddressClientService addressClientService;

    @Mock
    private AddressClient addressClientMock;

    @BeforeEach
    void setUp() {
        RestClient.Builder builder = RestClient.builder();

        mockServer = MockRestServiceServer
                .bindTo(builder)
                .build();

        addressClient = new AddressClient(
                "http://localhost:1080",
                Duration.ofSeconds(5)
        );
    }

    @Test
    void testCapOk() {
        mockServer.expect(requestTo(
                        "http://localhost:1080/api/indirizzi/verifica?cap=20100"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(
                        """
                        {
                              "cap": "20100",
                              "comune": "Milano",
                              "valido": true
                        }
                        """,
                        org.springframework.http.MediaType.APPLICATION_JSON
                ));
        AddressResponse response = addressClient.verificaCap("20100");

        assertNotNull(response);

        assertTrue(response.getValido());
    }

    @Test
    void testCap500() {

        mockServer.expect(requestTo(
                        "http://localhost:1080/api/indirizzi/verifica?cap=9999"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withServerError());

        MyAppException exception = assertThrows(
                MyAppException.class,
                () -> addressClient.verificaCap("99999")
        );

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getCode());
        assertEquals("Controllo del cap al momento non disponibile", exception.getMessage());
    }

    @Test
    void testCap504() {

        mockServer.expect(requestTo(
                        "http://localhost/api/indirizzi/verifica?cap=88888"))
                .andRespond(request -> {

                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new IOException(e);
                    }

                    return new MockClientHttpResponse(
                            """
                            {
                                  "cap": "88888",
                                  "comune": "Milano",
                                  "valido": true
                            }
                        """.getBytes(StandardCharsets.UTF_8),
                            HttpStatus.OK
                    );
                });

        MyAppException exception = assertThrows(
                MyAppException.class,
                () -> addressClient.verificaCap("88888")
        );

        assertEquals(HttpStatus.GATEWAY_TIMEOUT, exception.getCode());
        assertEquals("Timeout durante la verifica del cap", exception.getMessage());
    }

    @Test
    void testCap200False() {
        String cap = "0000";

        AddressResponse addressResponse = new AddressResponse();

        addressResponse.setCap(cap);
        addressResponse.setValido(false);

        when(addressClientMock.verificaCap(any(String.class))).thenReturn(addressResponse);

        MyAppException ex = assertThrows(
                MyAppException.class, () -> {
                    addressClientService.checkCap(cap);
                }
        );
        assertEquals("Cap: " + cap + ", non ha superato la verifica esterna", ex.getMessage());
        assertEquals(HttpStatus.OK, ex.getCode());
    }

    @Test
    void testCap200True() {
        String cap = "20100";

        AddressResponse addressResponse = new AddressResponse();
        addressResponse.setCap(cap);
        addressResponse.setValido(true);

        when(addressClientMock.verificaCap(any(String.class)))
                .thenReturn(addressResponse);

        assertDoesNotThrow(() ->
                addressClientService.checkCap(cap)
        );

        verify(addressClientMock, times(1)).verificaCap(cap);
    }
}
