package com.iamnana.consumer.resttemplate;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/*
    This was to demonstrate how restTemplate works.
    This is the client which connects to other microservice
 */
@Service
@RequiredArgsConstructor
public class RestTemplateClient {

    private final RestTemplate restTemplate;
    private final String PROVIDER_URL = "http://provider";


    public String getInstanceInfo(){
        return restTemplate.getForObject(PROVIDER_URL + "/instance-info", String.class);
    }

}
