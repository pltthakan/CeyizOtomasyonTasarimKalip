package com.example.otomasyon.ekran;

import com.example.otomasyon.urun.Urun;
import com.example.otomasyon.urun.UrunDAO;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.util.List;

public class UrunListele extends Application {

    private TableView<Urun> table;

    @Override
    public void start(Stage primaryStage) {
        table = new TableView<>();

        TableColumn<Urun, String> urunIDCol = new TableColumn<>("Ürün Adı");
        urunIDCol.setCellValueFactory(new PropertyValueFactory<>("urunID"));

        TableColumn<Urun, Double> fiyatCol = new TableColumn<>("Fiyat");
        fiyatCol.setCellValueFactory(new PropertyValueFactory<>("fiyat"));

        TableColumn<Urun, String> detayCol = new TableColumn<>("Detay");
        detayCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDetay()));

        table.getColumns().addAll(urunIDCol, fiyatCol, detayCol);

        try {
            Connection connection = com.example.otomasyon.veritabani.DBConnection.getInstance().getConnection();
            UrunDAO dao = new UrunDAO(connection);  // Burada connection veriyoruz
            List<Urun> urunler = dao.urunleriGetir();
            ObservableList<Urun> observableList = FXCollections.observableArrayList(urunler);
            table.setItems(observableList);
        } catch (Exception e) {
            e.printStackTrace(); // Hatayı konsola basar
        }




        VBox root = new VBox(table);
        Scene scene = new Scene(root, 600, 400);

        primaryStage.setTitle("Ürün Listesi");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
