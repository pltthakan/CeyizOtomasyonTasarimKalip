// src/test/java/com/example/otomasyon/strategy/NormalFiyatStrategyTest.java
package com.example.otomasyon.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NormalFiyatStrategyTest {

    @Test
    void hesapla_VerilenFiyatAyniDonmeli() {
        NormalFiyatStrategy strategy = new NormalFiyatStrategy();
        double original = 150.0;
        double result = strategy.hesapla(original);
        assertEquals(original, result, "Normal strateji orijinal fiyatı aynen döndürmeli");
    }
}
