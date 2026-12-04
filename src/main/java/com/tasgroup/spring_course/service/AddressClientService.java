package com.tasgroup.spring_course.service;

import com.tasgroup.spring_course.client.AddressClient;
import com.tasgroup.spring_course.client.model.AddressResponse;
import com.tasgroup.spring_course.exception.MyAppException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressClientService {

    private final AddressClient addressClient;

    public void checkCap(String cap) {
        AddressResponse addressResponse = addressClient.verificaCap(cap);
        if(!addressResponse.getValido()){
            throw new MyAppException("Cap: " + cap + ", non ha superato la verifica esterna", HttpStatus.OK);
        }
    }
}
