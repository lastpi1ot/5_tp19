package com.example.Voiture;

import com.example.Voiture.entities.Voiture;
import com.example.Voiture.models.Client;
import com.example.Voiture.repositories.VoitureRepository;
import com.example.Voiture.services.ClientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

/**
 * Application de service voiture
 */
@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication
public class VoitureApplication {
    public static void main(String[] args) {
        SpringApplication.run(VoitureApplication.class, args);
    }

    /*
     * @Bean
     * CommandLineRunner initialiserBaseH2(VoitureRepository voitureRepository,
     * ClientService clientService) {
     * return args -> {
     * Client c1 = clientService.clientById(2L);
     * Client c2 = clientService.clientById(1L);
     * voitureRepository.save(new Voiture(1L, "Toyota", "A 25 333", "Corolla", 1L,
     * c2));
     * voitureRepository.save(new Voiture(2L, "Renault", "B 6 3456", "Megane", 1L,
     * c2));
     * voitureRepository.save(new Voiture(3L, "Peugeot", "A 55 4444", "301", 2L,
     * c1));
     * };
     * }
     */
}
