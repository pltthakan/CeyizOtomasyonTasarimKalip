package com.example.otomasyon.veritabani;

import java.sql.*;

public class DBSetup {
    public static void setupDatabase(Connection connection) {
        try {
            Statement statement = connection.createStatement();

            // Urun Tablosu
            String createUrunTable = "CREATE TABLE IF NOT EXISTS urun (" +
                    "urun_id SERIAL PRIMARY KEY, " +
                    "urun_adi VARCHAR(100), " +
                    "fiyat DOUBLE PRECISION, " +
                    "attr1 VARCHAR(100), " +
                    "attr2 VARCHAR(100), " +
                    "urun_tipi VARCHAR(50)" + // ürün tipi baştan eklendi
                    ");";
            statement.executeUpdate(createUrunTable);

            // Satıcı Tablosu
            String createSaticiTable = "CREATE TABLE IF NOT EXISTS satici (" +
                    "satici_id SERIAL PRIMARY KEY, " +
                    "ad_soyad VARCHAR(100), " +
                    "yas INTEGER" +
                    ");";
            statement.executeUpdate(createSaticiTable);

            // Satış Tablosu
            String createSatisTable = "CREATE TABLE IF NOT EXISTS satis (" +
                    "satis_id SERIAL PRIMARY KEY, " +
                    "toplam_tutar DOUBLE PRECISION, " +
                    "satis_tipi VARCHAR(50), " +
                    "satis_tarihi DATE" +
                    ");";
            statement.executeUpdate(createSatisTable);

            // Stok Tablosu
            String createStokTable = "CREATE TABLE IF NOT EXISTS stok (" +
                    "stok_id SERIAL PRIMARY KEY, " +
                    "kalan_miktar DOUBLE PRECISION, " +
                    "satilan_miktar DOUBLE PRECISION" +
                    ");";
            statement.executeUpdate(createStokTable);

            // Fatura Tablosu
            String createFaturaTable = "CREATE TABLE IF NOT EXISTS fatura (" +
                    "fatura_id SERIAL PRIMARY KEY, " +
                    "odeme_durumu VARCHAR(50), " +
                    "fatura_tarihi DATE" +
                    ");";
            statement.executeUpdate(createFaturaTable);

            // Musteri Tablosu
            String createMusteriTable = "CREATE TABLE IF NOT EXISTS musteri (" +
                    "tc VARCHAR(11) PRIMARY KEY, " +
                    "adres VARCHAR(200), " +
                    "telefon_numarasi VARCHAR(100)" +
                    ");";
            statement.executeUpdate(createMusteriTable);

            // Yeni oluşturulacak Musteri_Telefon Tablosu
            String createMusteriTelefonTable = "CREATE TABLE IF NOT EXISTS musteri_telefon (" +
                    "tc VARCHAR(11), " +
                    "telefon_numarasi VARCHAR(100), " +
                    "FOREIGN KEY (tc) REFERENCES musteri(tc)" +
                    ");";
            statement.executeUpdate(createMusteriTelefonTable);

            System.out.println("Veritabanı ve tablolar başarıyla oluşturuldu.");
        } catch (SQLException e) {
            System.out.println("Veritabanı tablo oluşturulurken hata oluştu: " + e.getMessage());
        }
    }
}
