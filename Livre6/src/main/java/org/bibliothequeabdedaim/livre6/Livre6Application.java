package org.bibliothequeabdedaim.livre6;

import org.bibliothequeabdedaim.livre6.entities.Livre;
import org.bibliothequeabdedaim.livre6.repository.livrerepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Livre6Application {

    public static void main(String[] args) {
        SpringApplication.run(Livre6Application.class, args);
    }

    @Bean
    CommandLineRunner run(livrerepository livreRepository) {
        return args -> {
            livreRepository.save(
                    Livre.builder()
                            .titre("book1")
                            .auteur("book1")
                            .build()
            );

            livreRepository.save(
                    Livre.builder()
                            .titre("book2")
                            .auteur("book2")
                            .build()
            );

            livreRepository.save(
                    Livre.builder()
                            .titre("book3")
                            .auteur("book3")
                            .build()
            );
        };
    }
}
