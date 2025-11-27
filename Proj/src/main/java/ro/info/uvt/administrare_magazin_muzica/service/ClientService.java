package ro.info.uvt.administrare_magazin_muzica.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.info.uvt.administrare_magazin_muzica.model.Client;
import ro.info.uvt.administrare_magazin_muzica.repository.ClientRepository;

import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public boolean autentific(String username, String parola) {
        Optional<Client> client = clientRepository.findByUsernameAndParola(username, parola);
        return client.isPresent();
    }

    public Client add(Client c) {
        return clientRepository.save(c);
    }

    public Optional<Client> getClient(Long id) {
        return clientRepository.findById(id);
    }

    public void delete(Long id) {
        clientRepository.deleteById(id);
    }
}
