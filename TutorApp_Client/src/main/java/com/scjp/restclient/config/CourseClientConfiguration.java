package com.scjp.restclient.config;

import com.fasterxml.jackson.jakarta.rs.json.JacksonJsonProvider;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CourseClientConfiguration {

    @Bean(destroyMethod = "close")
    public Client courseRestClient() {
        return ClientBuilder.newBuilder().register(JacksonJsonProvider.class).build();
    }
}
