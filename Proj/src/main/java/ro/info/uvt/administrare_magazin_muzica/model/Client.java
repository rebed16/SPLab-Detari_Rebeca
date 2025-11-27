package ro.info.uvt.administrare_magazin_muzica.model;

import jakarta.persistence.*;

@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String parola;

    public Client() {}

    public Client(String username, String parola) {
        this.username = username;
        this.parola = parola;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getParola() {
        return parola;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setParola(String parola) {
        this.parola = parola;
    }
}
