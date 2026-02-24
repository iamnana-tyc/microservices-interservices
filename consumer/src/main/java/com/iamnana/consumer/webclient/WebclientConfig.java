package com.iamnana.consumer.webclient;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebclientConfig {

//    @Bean
//    @LoadBalanced
//    public WebClient.Builder loadBalanceWebClientBuilder(){
//        return WebClient.builder();
//    }

    @Bean
    public WebClient webClient(WebClient.Builder builder){
        return builder
                .baseUrl("http://provider")
                .build();
    }
}
