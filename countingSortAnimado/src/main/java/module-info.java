module org.example.coutingsortanimado {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.coutingsortanimado to javafx.fxml;
    exports org.example.coutingsortanimado;
}