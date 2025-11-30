package com.example.otomasyon.strategy;

public class PriceCalculator {
    private FiyatHesaplamaStrategy strategy;

    public PriceCalculator(FiyatHesaplamaStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(double fiyat) {
        return strategy.hesapla(fiyat);
    }

    public void setStrategy(FiyatHesaplamaStrategy strategy) {
        this.strategy = strategy;
    }
}
