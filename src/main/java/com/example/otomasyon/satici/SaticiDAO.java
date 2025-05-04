package com.example.otomasyon.satici;

import com.example.otomasyon.veritabani.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SaticiDAO {
    public void saticiEkle(Satici satici) {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO satici (ad_soyad, telefon) VALUES (?, ?)";

        try {
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setString(1, satici.getAdSoyad());
            statement.setString(2, satici.getTelefon());

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Satıcı başarıyla eklendi.");
            }
        } catch (SQLException e) {
            System.out.println("Satıcı eklenirken hata oluştu: " + e.getMessage());
        }
    }
}


