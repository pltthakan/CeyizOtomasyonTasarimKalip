package com.example.otomasyon;

import com.example.otomasyon.urun.Nevresim;
import com.example.otomasyon.urun.Perde;
import com.example.otomasyon.urun.Urun;

public class UrunFactory {
    public static Urun createUrun(String urunTipi, String urunID, double fiyat, String attr1, String attr2) {
        if (urunTipi == null) {
            System.out.println("Uyarı: Ürün tipi NULL geldi. Default olarak Nevresim oluşturuluyor.");
            urunTipi = "Nevresim";  // Default bir tip atanıyor
        }

        switch (urunTipi.toLowerCase()) {
            case "nevresim":
                return new Nevresim(urunID, fiyat, attr1, attr2);
            case "perde":
                return new Perde(urunID, fiyat, attr1, attr2);
            default:
                throw new IllegalArgumentException("Bilinmeyen ürün tipi: " + urunTipi);
        }
    }
}
