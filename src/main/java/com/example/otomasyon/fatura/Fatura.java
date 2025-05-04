package com.example.otomasyon.fatura;

import java.util.Date;

public class Fatura {
    private int faturaID; // Primary Key
    private String ödemeDurumu;
    private Date faturaTarihi; // Derived Attribute

    // Constructor
    public Fatura(int faturaID, String ödemeDurumu) {
        this.faturaID = faturaID;
        this.ödemeDurumu = ödemeDurumu;
        this.faturaTarihi = new Date(); // Güncel tarih
    }

    // Getter ve Setter
    public int getFaturaID() {
        return faturaID;
    }

    public String getÖdemeDurumu() {
        return ödemeDurumu;
    }

    public Date getFaturaTarihi() {
        return faturaTarihi;
    }
}
