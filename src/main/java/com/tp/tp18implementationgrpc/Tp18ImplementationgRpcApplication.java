package com.tp.tp18implementationgrpc;

import com.tp.tp18implementationgrpc.entities.Compte;
import com.tp.tp18implementationgrpc.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
public class Tp18ImplementationgRpcApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp18ImplementationgRpcApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository){
        return args -> {
            compteRepository.save(new Compte(UUID.randomUUID().toString(), 2500, "2025-01-01", "EPARGNE"));
            compteRepository.save(new Compte(UUID.randomUUID().toString(), 3000, "2025-01-01", "COURANT"));
            compteRepository.save(new Compte(UUID.randomUUID().toString(), 5000, "2025-01-01", "EPARGNE"));

            compteRepository.findAll().forEach(c -> {
                System.out.println(c.toString());
            });
        };
    }
}
