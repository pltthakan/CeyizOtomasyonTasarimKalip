package com.example.otomasyon.strategy;

public class IndirimliFiyatStrategy implements FiyatHesaplamaStrategy {
    private final double indirimOrani;

    public IndirimliFiyatStrategy(double indirimOrani) {
        this.indirimOrani = indirimOrani;
    }

    @Override
    public double hesapla(double fiyat) {
        // Belirtilen oranda indirim uygula
        return fiyat * (1 - indirimOrani);
    }
}
