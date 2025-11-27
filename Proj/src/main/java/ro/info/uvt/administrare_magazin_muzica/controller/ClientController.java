package ro.info.uvt.administrare_magazin_muzica.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ro.info.uvt.administrare_magazin_muzica.model.Client;
import ro.info.uvt.administrare_magazin_muzica.service.ClientService;

import java.util.Optional;

@RestController
@RequestMapping("/clienti")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping("/register")
    public Client addClient(@RequestBody Client client) {
        return clientService.add(client);
    }

    @PostMapping("/login")
    public boolean login(@RequestParam String username, @RequestParam String parola) {
        return clientService.autentific(username, parola);
    }

    @GetMapping("/{id}")
    public Optional<Client> getClient(@PathVariable Long id) {
        return clientService.getClient(id);
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.delete(id);
    }
}
