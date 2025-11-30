package com.example.otomasyon.musteri;

import java.util.List;

public class Musteri {
    private String tc; // Primary Key
    private String adres;
    private List<String> telefonNumarası; // Multivalued Attribute

    // Constructor
    public Musteri(String tc, String adres, List<String> telefon) {
        this.tc = tc;
        this.adres = adres;
        this.telefonNumarası = telefon;
    }

    // Getter ve Setter
    public String getTc() {
        return tc;
    }

    public String getAdres() {
        return adres;
    }

    public List<String> getTelefonNumarası() {
        return telefonNumarası;
    }

    public void setTelefonNumarası(List<String> telefonNumarası) {
        this.telefonNumarası = telefonNumarası;
    }

}
