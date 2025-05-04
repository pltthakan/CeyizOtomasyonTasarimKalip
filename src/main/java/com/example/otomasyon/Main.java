package com.example.otomasyon;

import com.example.otomasyon.urun.Perde;
import com.example.otomasyon.urun.Nevresim;
import com.example.otomasyon.facade.UrunFacade;
import com.example.otomasyon.urun.Urun;
import com.example.otomasyon.veritabani.DBConnection;
import com.example.otomasyon.veritabani.DBSetup;

import java.sql.Connection;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Veritabanı bağlantısını al
        Connection connection = DBConnection.getInstance().getConnection();

        if (connection != null) {
            try {
                // Veritabanı yapısını oluştur
                DBSetup.setupDatabase(connection);

                // Facade sınıfını oluştur
                UrunFacade urunFacade = new UrunFacade(connection);

                // Yeni ürün ekle
                Perde perde = new Perde("P123", 100.0, "Çiçek Deseni", "2 metre");
                urunFacade.urunEkle(perde);

                Nevresim nevresim = new Nevresim("N456", 150.0, "Mavi", "Queen");
                urunFacade.urunEkle(nevresim);

                // Ürünleri listele
                List<Urun> urunListesi = urunFacade.urunleriGetir();
                System.out.println("Ürün Listesi:");
                for (Urun urun : urunListesi) {
                    System.out.println(urun.getDetay());
                }

            } catch (Exception e) {
                System.err.println("Veritabanı işlemleri sırasında hata oluştu: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Bağlantı hatası!");
        }
    }
}
