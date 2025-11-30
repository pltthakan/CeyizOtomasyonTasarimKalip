package com.example.otomasyon.strategy;

public class NormalFiyatStrategy implements FiyatHesaplamaStrategy {
    @Override
    public double hesapla(double fiyat) {
        // Hiçbir indirim yok
        return fiyat;
    }
}