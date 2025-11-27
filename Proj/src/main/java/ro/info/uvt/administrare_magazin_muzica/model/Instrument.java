package ro.info.uvt.administrare_magazin_muzica.model;

import jakarta.persistence.*;

@Entity
public class Instrument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String instrument;
    private String tipInstrument;
    private String brand;
    private String material;
    private String culoare;
    private double pret;

    public Instrument() {}

    public Instrument(String instrument, String tipInstrument, String brand,
                             String material, String culoare, double pret) {
        this.instrument = instrument;
        this.tipInstrument = tipInstrument;
        this.brand = brand;
        this.material = material;
        this.culoare = culoare;
        this.pret = pret;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public Long getId() {
        return id;
    }

    public String getInstrument() {
        return instrument;
    }

    public String getTipInstrument() {
        return tipInstrument;
    }

    public String getBrand() {
        return brand;
    }

    public String getMaterial() {
        return material;
    }

    public String getCuloare() {
        return culoare;
    }

    public double getPret() {
        return pret;
    }

    public void setInstrument(String instrument) {
        this.instrument = instrument;
    }

    public void setTipInstrument(String tipInstrument) {
        this.tipInstrument = tipInstrument;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public void setCuloare(String culoare) {
        this.culoare = culoare;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }
}
