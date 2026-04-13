package org.example.bucketsortanimado;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Principal extends Application
{
    AnchorPane painel;

    @Override
    public void start(Stage stage) throws Exception
    {
        stage.setTitle("Bucket Sort Animado");
        painel = new AnchorPane();

        Button buttonBucket = new Button();
        buttonBucket.setText("Bucket Sort");
        buttonBucket.setLayoutX(260);
        buttonBucket.setLayoutY(130);
        buttonBucket.setOnAction(event -> {
            BucketSort bucketSort = new BucketSort();
            try
            {
                stage.close();
                bucketSort.start(new Stage());
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        });

        painel.getChildren().addAll(buttonBucket);

        Scene scene = new Scene(painel, 600, 300);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}