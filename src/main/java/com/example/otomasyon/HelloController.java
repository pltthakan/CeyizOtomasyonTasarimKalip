package com.example.otomasyon;

import com.example.otomasyon.satici.Satici;
import com.example.otomasyon.satici.SaticiDAO;
import com.example.otomasyon.musteri.Musteri;
import com.example.otomasyon.musteri.MusteriDAO;
import com.example.otomasyon.urun.Nevresim;
import com.example.otomasyon.urun.Perde;
import com.example.otomasyon.urun.Urun;
import com.example.otomasyon.facade.UrunFacade;
import com.example.otomasyon.veritabani.DBConnection;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import java.sql.Connection;
import java.util.Arrays;

public class HelloController {

    @FXML
    private ComboBox<String> urunTipiComboBox;
    @FXML
    private TextField urunIDField;
    @FXML
    private TextField fiyatField;
    @FXML
    private TextField renkField;
    @FXML
    private TextField boyutField;
    @FXML
    private TextField desenField;
    @FXML
    private TextField uzunlukField;
    @FXML
    private Label welcomeText;

    private UrunFacade urunFacade;

    // Satıcı Giriş Alanları
    @FXML
    private TextField saticiAdSoyadField;
    @FXML
    private TextField saticiTelefonField;

    // Müşteri Giriş Alanları
    @FXML
    private TextField musteriAdSoyadField;
    @FXML
    private TextField musteriTelefonField;

    // Satıcı Ekleme Butonuna Tıklama İşlemi
    @FXML
    protected void onSaticiEkleButtonClick() {
        String adSoyad = saticiAdSoyadField.getText();
        String telefon = saticiTelefonField.getText();

        // Satıcı nesnesi oluşturuluyor
        Satici satici = new Satici(0, adSoyad, telefon); // 0, satıcı ID'si veritabanı tarafından otomatik artar.

        // Satıcıyı eklemek için DAO kullanıyoruz
        SaticiDAO saticiDAO = new SaticiDAO();
        saticiDAO.saticiEkle(satici);

        // Başarı mesajı
        welcomeText.setText("Satıcı başarıyla eklendi: " + satici.getAdSoyad());
    }

    // Ürün Ekleme Butonuna Tıklama İşlemi
    @FXML
    protected void onUrunEkleButtonClick() {
        String urunTipi = urunTipiComboBox.getValue();
        String urunID = urunIDField.getText();
        double fiyat = Double.parseDouble(fiyatField.getText());

        // Nevresim veya Perde özelliklerini almak
        String attr1 = (renkField.isVisible()) ? renkField.getText() : (desenField.isVisible() ? desenField.getText() : "");
        String attr2 = (boyutField.isVisible()) ? boyutField.getText() : (uzunlukField.isVisible() ? uzunlukField.getText() : "");

        Urun urun = null;
        if ("Nevresim".equals(urunTipi)) {
            urun = new Nevresim(urunID, fiyat, attr1, attr2); // Nevresim nesnesi oluşturuluyor
        } else if ("Perde".equals(urunTipi)) {
            urun = new Perde(urunID, fiyat, attr1, attr2); // Perde nesnesi oluşturuluyor
        }

        if (urun != null) {
            // Ürün eklemek için UrunFacade kullanıyoruz
            urunFacade.urunEkle(urun); // Ürün veritabanına ekleniyor
            welcomeText.setText("Ürün başarıyla eklendi: " + urun.getDetay());
        } else {
            welcomeText.setText("Geçersiz ürün tipi!");
        }
    }

    @FXML
    protected void onMusteriEkleButtonClick() {
        String adSoyad = musteriAdSoyadField.getText();
        String telefon = musteriTelefonField.getText();

        // Müşteri nesnesi oluşturuluyor
        Musteri musteri = new Musteri(adSoyad, "Adres bilgisi buraya");  // Adres kısmını kullanıcıdan alabiliriz

        // Telefon numarasını listeye dönüştürüyoruz
        musteri.setTelefonNumarası(Arrays.asList(musteriTelefonField.getText()));

        // Müşteri nesnesini veritabanına eklemek için DAO kullanıyoruz
        MusteriDAO musteriDAO = new MusteriDAO();
        musteriDAO.musteriEkle(musteri);

        welcomeText.setText("Müşteri başarıyla eklendi: " + adSoyad);
    }


    // Başlangıçta, ComboBox için özellikleri belirliyoruz
    @FXML
    private void initialize() {
        urunTipiComboBox.setOnAction(event -> updateAttributes());

        // UrunFacade'i başlatıyoruz
        Connection connection = DBConnection.getInstance().getConnection();
        urunFacade = new UrunFacade(connection);
    }

    private void updateAttributes() {
        String urunTipi = urunTipiComboBox.getValue();

        // Başlangıçta tüm attribute'ları gizle
        renkField.setVisible(false);
        boyutField.setVisible(false);
        desenField.setVisible(false);
        uzunlukField.setVisible(false);

        // Seçilen ürüne göre attribute'ları göster
        if ("Nevresim".equals(urunTipi)) {
            renkField.setVisible(true); // Nevresim için renk alanını göster
            boyutField.setVisible(true); // Nevresim için boyut alanını göster
        } else if ("Perde".equals(urunTipi)) {
            desenField.setVisible(true); // Perde için desen alanını göster
            uzunlukField.setVisible(true); // Perde için uzunluk alanını göster
        }
    }
}
