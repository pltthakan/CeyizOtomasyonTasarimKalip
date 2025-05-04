package com.example.otomasyon.urun;

public abstract class Urun {
    private String urunID;
    private double fiyat;
    private String attr1;
    private String attr2;

    public Urun(String urunID, double fiyat, String attr1, String attr2) {
        this.urunID = urunID;
        this.fiyat = fiyat;
        this.attr1 = attr1;
        this.attr2 = attr2;
    }

    public String getUrunID() {
        return urunID;
    }

    public void setUrunID(String urunID) {
        this.urunID = urunID;
    }

    public double getFiyat() {
        return fiyat;
    }

    public void setFiyat(double fiyat) {
        this.fiyat = fiyat;
    }

    public String getAttr1() {
        return attr1;
    }

    public void setAttr1(String attr1) {
        this.attr1 = attr1;
    }

    public String getAttr2() {
        return attr2;
    }

    public void setAttr2(String attr2) {
        this.attr2 = attr2;
    }

    // Soyut metod: Her türetilmiş sınıf, kendi getDetay() metodunu implement edecek
    public abstract String getDetay();
}


