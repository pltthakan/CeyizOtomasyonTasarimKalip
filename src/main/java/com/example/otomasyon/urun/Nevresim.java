package com.example.otomasyon.urun;

public class Nevresim extends Urun {
    private String renk;
    private String boyut;

    public Nevresim(String urunID, double fiyat, String renk, String boyut) {
        super(urunID, fiyat, renk, boyut);  // parametreler üst sınıfa aktarılır
        this.renk = renk;
        this.boyut = boyut;
    }

    public String getRenk() {
        return renk;
    }

    public String getBoyut() {
        return boyut;
    }

    @Override
    public String getDetay() {
        return "Nevresim - Renk: " + renk + ", Boyut: " + boyut + ", Fiyat: " + getFiyat();
    }
}
