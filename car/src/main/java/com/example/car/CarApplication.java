package com.example.car;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Point d'entrée du microservice de gestion des voitures.
 * S'enregistre auprès de Consul pour la découverte de services.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class CarApplication {

    private static final Logger journal = LoggerFactory.getLogger(CarApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(CarApplication.class, args);
        journal.info(">>> Le Service Car (Consul Client) est démarré et prêt !");
    }

    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(5000);
        requestFactory.setReadTimeout(5000);
        restTemplate.setRequestFactory(requestFactory);

        return restTemplate;
    }
}
