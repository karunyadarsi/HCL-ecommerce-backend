package com.hcl.spring_demo.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
@Configuration
public class RestClientConfig {
 @Bean RestClient fakeStoreRestClient(RestClient.Builder builder) { return builder.baseUrl("https://fakestoreapi.com").build(); }
}