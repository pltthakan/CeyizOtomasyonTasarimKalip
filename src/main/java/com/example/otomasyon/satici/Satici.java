package com.example.otomasyon.satici;

public class Satici {
    private int saticiID;
    private String adSoyad;
    private String telefon;

    public Satici(int saticiID, String adSoyad, String telefon) {
        this.saticiID = saticiID;
        this.adSoyad = adSoyad;
        this.telefon = telefon;
    }

    public int getSaticiID() {
        return saticiID;
    }

    public void setSaticiID(int saticiID) {
        this.saticiID = saticiID;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public void setAdSoyad(String adSoyad) {
        this.adSoyad = adSoyad;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }
}

