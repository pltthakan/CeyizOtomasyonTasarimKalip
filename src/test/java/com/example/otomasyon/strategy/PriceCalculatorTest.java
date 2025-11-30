// src/test/java/com/example/otomasyon/strategy/PriceCalculatorTest.java
package com.example.otomasyon.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PriceCalculatorTest {

    @Test
    void calculate_WithNormalStrategy_ReturnsSame() {
        PriceCalculator calc = new PriceCalculator(new NormalFiyatStrategy());
        assertEquals(50.0, calc.calculate(50.0), 1e-6);
    }

    @Test
    void calculate_WithDiscountStrategy_ReturnsDiscounted() {
        PriceCalculator calc = new PriceCalculator(new IndirimliFiyatStrategy(0.2));
        assertEquals(80.0, calc.calculate(100.0), 1e-6);
    }

    @Test
    void setStrategy_ChangesBehavior() {
        PriceCalculator calc = new PriceCalculator(new NormalFiyatStrategy());
        assertEquals(100.0, calc.calculate(100.0), 1e-6);

        // Stratejiyi yüzde 50 indirime çevir
        calc.setStrategy(new IndirimliFiyatStrategy(0.5));
        assertEquals(50.0, calc.calculate(100.0), 1e-6);
    }
}
