package ro.info.uvt.administrare_magazin_muzica.model;

import jakarta.persistence.*;

@Entity
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeAlbum;
    private String numeArtist;
    private String gen;

    @Enumerated(EnumType.STRING)
    private Format format;

    private double pret;

    public enum Format {
        CD, VINIL
    }

    public Album() {}

    public Album(String numeAlbum, String numeArtist, String gen, Format format, double pret) {
        this.numeAlbum = numeAlbum;
        this.numeArtist = numeArtist;
        this.gen = gen;
        this.format = format;
        this.pret = pret;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getNumeAlbum() {
        return numeAlbum;
    }

    public String getNumeArtist() {
        return numeArtist;
    }

    public String getGen() {
        return gen;
    }

    public Format getFormat() {
        return format;
    }

    public double getPret() {
        return pret;
    }

    public void setNumeAlbum(String numeAlbum) {
        this.numeAlbum = numeAlbum;
    }

    public void setNumeArtist(String numeArtist) {
        this.numeArtist = numeArtist;
    }

    public void setGen(String gen) {
        this.gen = gen;
    }

    public void setFormat(Format format) {
        this.format = format;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }
}
