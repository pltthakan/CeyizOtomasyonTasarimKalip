module com.example.otomasyon {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.sql;

    opens com.example.otomasyon to javafx.fxml;
    opens com.example.otomasyon.urun to javafx.base;  // Bu satırı ekleyin
    exports com.example.otomasyon;

    // Eklenen satır: ekran paketini dışa ihraç et
    exports com.example.otomasyon.ekran;
}
