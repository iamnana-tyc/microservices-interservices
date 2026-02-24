package com.iamnana.consumer.httpinterface;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class HttpInterfaceConfig {

    /*
        The use of webclient configuration for http interface
    */

    @Bean
    @LoadBalanced
    public WebClient.Builder loadBalancerWebClientBuilder(){
        return WebClient.builder();
    }

    @Bean
    public ProviderHttpInterface webClientHttpInterface(WebClient.Builder webClientBuilder){
        WebClient webClient = webClientBuilder
                .baseUrl("http://provider")
                .build();

        WebClientAdapter webClientAdapter = WebClientAdapter.create(webClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory
                .builderFor(webClientAdapter).build();

        ProviderHttpInterface providerHttpInterface = factory.createClient(ProviderHttpInterface.class);

        return providerHttpInterface;
    }


       /*
       The use of RestClient configuration for http interface
       */
//    @Bean
//    @LoadBalanced
//    public RestClient.Builder restClientLoadBalancerBuilder(){
//        return RestClient.builder();
//    }
//
//    @Bean
//    public ProviderHttpInterface restClientHttpInterface(RestClient.Builder restClientBuilder){
//        RestClient restClient = restClientBuilder
//                .baseUrl("http://provider")
//                .build();
//
//        RestClientAdapter restClientAdapter = RestClientAdapter.create(restClient);
//        HttpServiceProxyFactory factory = HttpServiceProxyFactory
//                .builderFor(restClientAdapter).build();
//
//        ProviderHttpInterface service = factory.createClient(ProviderHttpInterface.class);
//
//        return service;
//    }

    /*
        This is rest template configuration for httpinterface
    */

//    @Bean
//    @LoadBalanced
//    public RestTemplate restTemplateLoadBalancer(){
//        return new RestTemplate();
//    }
//
//    @Bean
//    public ProviderHttpInterface restTemplateHttpInterface(RestTemplate restTemplate){
//       // RestTemplate restTemplate = new RestTemplate();
//        restTemplate.setUriTemplateHandler(new DefaultUriBuilderFactory("http://provider"));
//        RestTemplateAdapter templateAdapter = RestTemplateAdapter.create(restTemplate);
//        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(templateAdapter).build();
//        ProviderHttpInterface service = factory.createClient(ProviderHttpInterface.class);
//
//        return service;
//    }

}
