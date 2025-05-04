package com.example.otomasyon.satis;

import java.util.Date;

public class Satis {
    private int satisID;
    private double toplamTutar;
    private String satisTipi;
    private java.util.Date satisTarihi;

    public Satis(int satisID, double toplamTutar, String satisTipi, java.util.Date satisTarihi) {
        this.satisID = satisID;
        this.toplamTutar = toplamTutar;
        this.satisTipi = satisTipi;
        this.satisTarihi = satisTarihi;
    }

    public int getSatisID() {
        return satisID;
    }

    public void setSatisID(int satisID) {
        this.satisID = satisID;
    }

    public double getToplamTutar() {
        return toplamTutar;
    }

    public void setToplamTutar(double toplamTutar) {
        this.toplamTutar = toplamTutar;
    }

    public String getSatisTipi() {
        return satisTipi;
    }

    public void setSatisTipi(String satisTipi) {
        this.satisTipi = satisTipi;
    }

    public java.util.Date getSatisTarihi() {
        return satisTarihi;
    }

    public void setSatisTarihi(Date satisTarihi) {
        this.satisTarihi = satisTarihi;
    }

    // Getter metodu hatalıydı, doğru şekilde düzeltilmiştir
    public int getSatisId() {
        return satisID;  // Bu metodun eksik olduğunu kontrol edin
    }
}


