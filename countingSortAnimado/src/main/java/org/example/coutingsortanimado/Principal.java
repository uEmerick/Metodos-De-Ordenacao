package org.example.coutingsortanimado;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;

public class Principal extends Application
{
    AnchorPane painel;

    @Override
    public void start(Stage stage) throws Exception
    {
        stage.setTitle("Counting Sort.");
        painel = new AnchorPane();

        Button buttonCounting = new Button();
        buttonCounting.setText("Counting Sort");
        buttonCounting.setLayoutX(260);
        buttonCounting.setLayoutY(130);
        buttonCounting.setOnAction(event -> {
            CountingSort coutingSort = new CountingSort();
            try
            {
                stage.close();
                coutingSort.start(new Stage());
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        });

        painel.getChildren().addAll(buttonCounting);

        Scene scene = new Scene(painel, 600, 300);
        stage.setScene(scene);
        stage.show();
    }


    public static void main(String[] args) {
        launch();
    }
}