// src/test/java/com/example/otomasyon/strategy/IndirimliFiyatStrategyTest.java
package com.example.otomasyon.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IndirimliFiyatStrategyTest {

    @Test
    void hesapla_YuzdeOnIndirimUygular() {
        double indirimOrani = 0.10;
        double original = 200.0;
        IndirimliFiyatStrategy strategy = new IndirimliFiyatStrategy(indirimOrani);

        double expected = original * (1 - indirimOrani);
        double result = strategy.hesapla(original);

        assertEquals(expected, result, 1e-6, "%10 indirim doğru hesaplanmalı");
    }

    @Test
    void hesapla_FarkliOranIleCalisir() {
        double indirimOrani = 0.25;
        double original = 80.0;
        IndirimliFiyatStrategy strategy = new IndirimliFiyatStrategy(indirimOrani);

        double expected = original * 0.75;
        assertEquals(expected, strategy.hesapla(original), 1e-6);
    }
}
