package com.example.otomasyon.stok;

public class Stok {
    private int stokID; // Primary Key
    private int kalanMiktar; // Derived Attribute
    private int satılanMiktar; // Derived Attribute

    // Constructor
    public Stok(int stokID, int kalanMiktar, int satılanMiktar) {
        this.stokID = stokID;
        this.kalanMiktar = kalanMiktar;
        this.satılanMiktar = satılanMiktar;
    }

    // Getter ve Setter
    public int getStokID() {
        return stokID;
    }

    public int getKalanMiktar() {
        return kalanMiktar;
    }

    public int getSatılanMiktar() {
        return satılanMiktar;
    }
}

