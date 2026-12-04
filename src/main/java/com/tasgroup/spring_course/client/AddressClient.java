package com.tasgroup.spring_course.client;

import com.tasgroup.spring_course.client.model.AddressResponse;
import com.tasgroup.spring_course.exception.MyAppException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.net.SocketTimeoutException;
import java.time.Duration;

@Component
public class AddressClient {

    private final RestClient restClient;

    public AddressClient(
            @Value("${external.address.base-url}") String baseUrl,
            @Value("${external.address.read-timeout}") Duration readTimeout
    ) {
        SimpleClientHttpRequestFactory factory =
                new SimpleClientHttpRequestFactory();

        factory.setReadTimeout(readTimeout);

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .requestFactory(factory)
                .build();
    }

    public AddressResponse verificaCap(String cap) {

        try {
            return restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/api/indirizzi/verifica")
                            .queryParam("cap", cap)
                            .build())
                    .retrieve()
                    .body(AddressResponse.class);
        } catch (ResourceAccessException e){
            Throwable cause = e.getMostSpecificCause();

            if (cause instanceof SocketTimeoutException) {
                throw new MyAppException("Timeout durante la verifica del cap", HttpStatus.GATEWAY_TIMEOUT);
            }
            throw new MyAppException("Errore di comunicazione durante la verifica del cap", HttpStatus.BAD_GATEWAY);
        } catch (HttpClientErrorException.NotFound e) {
            throw new MyAppException("Cap: " + cap + " non esiste", HttpStatus.NOT_FOUND);
        } catch (RestClientException e) {
            throw new MyAppException("Controllo del cap al momento non disponibile", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
