module org.example.proyekpbo {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.proyekpbo to javafx.fxml;
    exports org.example.proyekpbo;
}