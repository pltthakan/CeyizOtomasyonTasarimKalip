package com.example.otomasyon.musteri;

import com.example.otomasyon.veritabani.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class MusteriDAO {

    public void musteriEkle(Musteri musteri) {
        Connection conn = DBConnection.getInstance().getConnection();

        // Müşteri bilgilerini ekleme
        String sql = "INSERT INTO musteri (tc, adres) VALUES (?, ?)";
        try {
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setString(1, musteri.getTc());
            statement.setString(2, musteri.getAdres());

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Müşteri başarıyla eklendi.");
            }

            // Telefon numaralarını ekleme (Her telefon numarasını ayrı bir satır olarak ekliyoruz)
            String phoneSql = "INSERT INTO musteri_telefon (tc, telefon_numarasi) VALUES (?, ?)";
            for (String telefon : musteri.getTelefonNumarası()) {
                PreparedStatement phoneStatement = conn.prepareStatement(phoneSql);
                phoneStatement.setString(1, musteri.getTc());
                phoneStatement.setString(2, telefon);
                phoneStatement.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Müşteri eklenirken hata oluştu: " + e.getMessage());
        }
    }
}
