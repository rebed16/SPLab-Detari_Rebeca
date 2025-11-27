package ro.info.uvt.administrare_magazin_muzica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.info.uvt.administrare_magazin_muzica.model.Client;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByUsernameAndParola(String username, String parola);
}
