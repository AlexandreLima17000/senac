module com.example.novo_proj {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.novo_proj to javafx.fxml;
    exports com.example.novo_proj;
}