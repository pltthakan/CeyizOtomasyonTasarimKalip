package com.example.otomasyon.facade;

import com.example.otomasyon.urun.Urun;
import com.example.otomasyon.urun.UrunDAO;

import java.sql.Connection;
import java.util.List;

public class UrunFacade {
    private Connection connection;
    private UrunDAO urunDAO;

    public UrunFacade(Connection connection) {
        this.connection = connection;
        this.urunDAO = new UrunDAO(connection);  // UrunDAO sınıfını burada başlatıyoruz
    }

    // Ürünleri listele
    public List<Urun> urunleriGetir() {
        return urunDAO.urunleriGetir();  // UrunDAO'yu kullanarak ürünleri getiriyoruz
    }

    // Yeni ürün ekle
    public void urunEkle(Urun urun) {
        urunDAO.urunEkle(urun);  // UrunDAO'yu kullanarak ürünü ekliyoruz
    }
}
