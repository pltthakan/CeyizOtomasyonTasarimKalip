package com.example.otomasyon.musteri;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
// MusteriDAO sınıfının musteriEkle() metodunun doğru çalışıp çalışmadığını test eder.
// Kodun amacı, müşteri ve telefon numaralarının veritabanına düzgün şekilde eklenip eklenmediğini kontrol etmektir.

class MusteriDAOTest {

    private static Connection conn;
    private MusteriDAO musteriDAO;

    @BeforeAll
    static void initAll() throws Exception {
        // Test DB bağlantısı
        conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/ceyizciotomasyonu", // Sizin DB adınız
                "postgres",                                          // Kullanıcı adınız
                "7478"                                               // Şifreniz
        );
        // Test öncesi tabloları temizleyelim
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("TRUNCATE TABLE musteri_telefon, musteri");
        }
    }

    @BeforeEach
    void setUp() {
        // DAO, kendi DBConnection singleton’ını kullanıyor
        musteriDAO = new MusteriDAO();
    }

    @AfterAll
    static void tearDownAll() throws Exception {
        conn.close();
    }



    @Test
    @DisplayName("musteriEkle - müşteri ve telefon numaraları eklenmeli")
    void testMusteriEkle() throws Exception {
        List<String> telefon = new ArrayList<>();
        telefon.add("05551234567");
        telefon.add("05327654321");
        // 1) Yeni müşteri nesnesi
        Musteri m = new Musteri(
                "82345678901",
                "Malatya,Yesilyurt",
                telefon



        );

        // 2) DAO ile ekle
        musteriDAO.musteriEkle(m);

        // 3) musteri tablosundan kontrol
        String sql = "SELECT adres FROM musteri WHERE tc = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getTc());
            try (ResultSet rs = ps.executeQuery()) {
                assertTrue(rs.next(), "Müşteri kaydı bulunmalı");
                assertEquals(m.getAdres(), rs.getString("adres"));
            }
        }

        // 4) musteri_telefon tablosundan kontrol
        String phoneSql = "SELECT telefon_numarasi FROM musteri_telefon WHERE tc = ?";
        List<String> telefonlar = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(phoneSql)) {
            ps.setString(1, m.getTc());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    telefonlar.add(rs.getString("telefon_numarasi"));
                }
            }
        }
        assertEquals(m.getTelefonNumarası().size(), telefonlar.size(), "Telefon adedi eşleşmeli");
        assertTrue(telefonlar.containsAll(m.getTelefonNumarası()), "Telefon numaraları eşleşmeli");
    }
}
