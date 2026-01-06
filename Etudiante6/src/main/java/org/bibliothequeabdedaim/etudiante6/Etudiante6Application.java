package org.bibliothequeabdedaim.etudiante6;

import org.bibliothequeabdedaim.etudiante6.entities.Etudiant;
import org.bibliothequeabdedaim.etudiante6.repository.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Etudiante6Application {

    public static void main(String[] args) {
        SpringApplication.run(
                Etudiante6Application.class, args);
    }

    @Bean
    CommandLineRunner run(EtudiantRepository etudiantRepository) {
        return args -> {

            Etudiant e1 = Etudiant.builder()
                    .nom("ayoub")

                    .email("ayoub@gmail.com")
                    .build();
            etudiantRepository.save(e1);

            Etudiant e2 = Etudiant.builder()
                    .nom("Elasri")

                    .email("saad.elasri@gmail.com")
                    .build();
            etudiantRepository.save(e2);

            Etudiant e3 = Etudiant.builder()
                    .nom("Abdedaim")

                    .email("ayoub.abdedaim@gmail.com")
                    .build();
            etudiantRepository.save(e3);
        };
    }
}
