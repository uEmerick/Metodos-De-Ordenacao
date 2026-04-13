module org.example.bucketsortanimado {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.bucketsortanimado to javafx.fxml;
    exports org.example.bucketsortanimado;
}