package com.example.otomasyon.urun;

public class Perde extends Urun {
    private String desen;
    private String uzunluk;

    public Perde(String urunID, double fiyat, String desen, String uzunluk) {
        super(urunID, fiyat, desen, uzunluk);  // parametreler üst sınıfa aktarılır
        this.desen = desen;
        this.uzunluk = uzunluk;
    }

    public String getDesen() {
        return desen;
    }

    public String getUzunluk() {
        return uzunluk;
    }

    @Override
    public String getDetay() {
        return "Perde - Desen: " + desen + ", Uzunluk: " + uzunluk + ", Fiyat: " + getFiyat();
    }
}



