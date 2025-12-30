package ma.projet.grpc.config;

import ma.projet.grpc.entities.Compte;
import ma.projet.grpc.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(CompteRepository repository) {
        return args -> {
            repository.save(new Compte(null, 5000.0f, LocalDate.now().toString(), "COURANT"));
            repository.save(new Compte(null, 10000.0f, LocalDate.now().toString(), "EPARGNE"));
            repository.save(new Compte(null, 3500.0f, LocalDate.now().toString(), "COURANT"));
            repository.save(new Compte(null, 7500.0f, LocalDate.now().toString(), "EPARGNE"));

            System.out.println("Base de données initialisée avec " + repository.count() + " comptes.");
        };
    }
}