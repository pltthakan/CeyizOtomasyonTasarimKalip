package com.example.otomasyon.urun;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

// UrunDAO sınıfının urunEkle() ve urunleriGetir() metodlarının doğru çalışıp çalışmadığını test eder

class UrunDAOTest {

    private static Connection conn;
    private UrunDAO urunDAO;

    @BeforeAll
    static void initAll() throws Exception {
        // Test DB bağlantısı
        conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/ceyizciotomasyonu", // Sizin DB adınız
                "postgres",                                          // Kullanıcı adınız
                "7478"                                               // Şifreniz
        );
        // Her testten önce temiz bir tablo için:
        try (var stmt = conn.createStatement()) {
            stmt.executeUpdate("TRUNCATE TABLE urun");
        }
    }

    @BeforeEach
    void setUp() {
        urunDAO = new UrunDAO(conn);
    }

    @AfterAll
    static void tearDownAll() throws Exception {
        conn.close();
    }

    @Test
    @DisplayName("urunEkle - geçerli urun eklenmeli ve listeden dönebilmeli")
    void testUrunEkleVeGetir() throws Exception {
        // 1) Yeni bir Nevresim nesnesi oluştur
        Nevresim n = new Nevresim(
                "ID123",     // urunID parametresi
                150.0,       // fiyat
                "kırmızı",   // renk
                "200x220"    // boyut
        );

        // 2) DAO ile ekle
        urunDAO.urunEkle(n);

        // 3) DAO ile getir
        List<Urun> list = urunDAO.urunleriGetir();

        // 4) Assertions
        assertNotNull(list, "Liste null olmamalı");
        assertFalse(list.isEmpty(), "Liste en az bir ürün içermeli");

        // Eklenen ürünü bulalım
        boolean found = list.stream()
                .anyMatch(u -> u instanceof Nevresim
                        && ((Nevresim)u).getRenk().equals("kırmızı")
                        && ((Nevresim)u).getBoyut().equals("200x220")
                        && u.getFiyat() == 150.0);
        assertTrue(found, "Eklenen Nevresim listede bulunmalı");
    }
}
