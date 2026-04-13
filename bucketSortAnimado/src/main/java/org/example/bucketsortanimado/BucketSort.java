package org.example.bucketsortanimado;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class BucketSort extends Application
{
    private AnchorPane painel;
    private Button buttonComecar;
    private Button[] buttons;
    private TextArea textArea;

    // Código do Bucket Sort para mostrar na tela durante a animação
    private static final String BucketSortCode = """
            public void bucketSort()
            {
                int numBuckets = 5;
                List<List<Integer>> buckets = new ArrayList<>();
                for(int i = 0; i < numBuckets; i++)
                    buckets.add(new ArrayList<>());
            
                // Distribuir os elementos nos buckets
                for(int i = 0; i < vetor.length; i++)
                {
                    int num = getNumero(i);
                    int bIndex = num / 10;
                    buckets.get(bIndex).add(num);
                }
            
                // Ordenar cada bucket e recolocar no vetor original
                int index = 0;
                for(int i = 0; i < numBuckets; i++)
                {
                    Collections.sort(buckets.get(i));
                    for(int j = 0; j < buckets.get(i).size(); j++)
                    {
                        vetor[index] = buckets.get(i).get(j);
                        index++;
                    }
                }
            }
            """;

    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("Bucket Sort Animado");
        painel = new AnchorPane();
        painel.setStyle("-fx-background-color: #f4f4f4;");
        // botão para começar a animação
        buttonComecar = new Button();
        buttonComecar.setStyle("-fx-background-color: #007bff; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");
        buttonComecar.setText("Começar");
        buttonComecar.setLayoutX(350);
        buttonComecar.setLayoutY(20);
        buttonComecar.setFont(new Font(14));
        buttonComecar.setMinWidth(180);
        painel.getChildren().add(buttonComecar);

        // Criando vetor de botões para representar a ordenação
        buttons = new Button[15];
        Text textVetor = new Text("Vetor Desordenado:");
        textVetor.setFont(new Font(14));
        textVetor.setLayoutX(10);
        textVetor.setLayoutY(90);
        desenharBotoes(painel, buttons, 100);
        addNumVetor();

        // Criando texto para informação do código
        Text textInfoCodigo = new Text("Código sendo executado:");
        textInfoCodigo.setFont(new Font(18));
        textInfoCodigo.setStyle("-fx-font-weight: bold;");
        textInfoCodigo.setLayoutX(950);
        textInfoCodigo.setLayoutY(80);
        painel.getChildren().add(textInfoCodigo);

        // Área de texto com o código
        textArea = new TextArea(BucketSortCode);
        textArea.setLayoutX(950);
        textArea.setLayoutY(90);
        textArea.setPrefWidth(500);
        textArea.setPrefHeight(600);
        textArea.setEditable(false);
        textArea.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 14; -fx-control-inner-background: #2b2b2b; -fx-text-fill: #a9b7c6;");

        painel.getChildren().addAll(textArea, textVetor);

        buttonComecar.setOnAction(event -> {
            buttonComecar.setDisable(true);
            bucketSortAnimado();
        });

        stage.setOnCloseRequest(event -> {
            Principal principal = new Principal();
            try {
                principal.start(new Stage());
            } catch(Exception e) {
                e.printStackTrace();
            }
        });

        Scene scene = new Scene(painel, 1500, 900);
        stage.setScene(scene);
        stage.show();
    }

    // Método que coloca os botões do array principal na tela
    private void desenharBotoes(AnchorPane painel, Button[] buttons, int posY)
    {
        int i = 0, size = buttons.length, posX = 10;

        while(i < size) {
            buttons[i] = new Button();
            buttons[i].setLayoutX(posX);
            buttons[i].setLayoutY(posY);
            buttons[i].setMinWidth(50);
            buttons[i].setMinHeight(50);
            buttons[i].setFont(new Font(14));
            buttons[i].setStyle("-fx-background-color: #ffffff; -fx-border-color: #cccccc; -fx-border-radius: 5; -fx-background-radius: 5; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 2);");
            painel.getChildren().add(buttons[i]);

            Text text = new Text(String.valueOf(i));
            text.setFont(new Font(12));
            text.setLayoutX(posX + 20);
            text.setLayoutY(posY + 65);
            painel.getChildren().add(text);

            posX = posX + 55;
            i++;
        }
    }

    // Método que coloca valores aleatórios de 0 a 49
    public void addNumVetor() {
        int num, i = 0, size = buttons.length;
        Random random = new Random();

        while(i < size) {
            num = random.nextInt(0, 50); // Números de 0 a 49 para caber em 5 buckets (0-9, 10-19...)
            buttons[i].setText(Integer.toString(num));
            i++;
        }
    }

    // Pegando os números dos botões
    private int getNumero(int pos) {
        return Integer.parseInt(buttons[pos].getText());
    }

    // Método que faz a animação do Bucket Sort
    private void bucketSortAnimado() {
        Text textInfoGeral = new Text("Informações gerais:");
        textInfoGeral.setFont(new Font(18));
        textInfoGeral.setStyle("-fx-font-weight: bold;");
        textInfoGeral.setLayoutX(10);
        textInfoGeral.setLayoutY(580);

        Text textDistribuicao = new Text("Aguardando início...");
        textDistribuicao.setFont(new Font(16));
        textDistribuicao.setLayoutX(10);
        textDistribuicao.setLayoutY(600);

        painel.getChildren().addAll(textInfoGeral, textDistribuicao);

        // Criando a visualização dos 5 Buckets (0-9, 10-19, 20-29, 30-39, 40-49)
        int numBuckets = 5;
        List<List<Button>> visualBuckets = new ArrayList<>();
        List<List<Integer>> dataBuckets = new ArrayList<>();

        int startY = 200;
        for (int i = 0; i < numBuckets; i++) {
            visualBuckets.add(new ArrayList<>());
            dataBuckets.add(new ArrayList<>());

            Text textBucket = new Text("Bucket " + i + " (" + (i * 10) + " - " + (i * 10 + 9) + "):");
            textBucket.setFont(new Font(14));
            textBucket.setLayoutX(10);
            textBucket.setLayoutY(startY + (i * 65) - 5);
            painel.getChildren().add(textBucket);
        }

        Task<Void> task = new Task<>() {
            @Override
            protected Void call() throws Exception {
                destacarLinha(2);
                Thread.sleep(700);

                destacarLinha(3);
                Thread.sleep(700);

                destacarLinha(4);
                Thread.sleep(700);

                // Distribuir os elementos nos buckets
                destacarLinha(8);
                Thread.sleep(700);
                for (int i = 0; i < buttons.length; i++) {
                    destacarLinha(10);
                    Thread.sleep(300);
                    int num = getNumero(i);

                    destacarLinha(11);
                    Thread.sleep(300);
                    int bIndex = num / 10; // Descobre de qual balde o número pertence

                    destacarLinha(12);
                    Thread.sleep(300);

                    int posAtual = i;

                    Platform.runLater(() -> {
                        textDistribuicao.setText("Lendo: " + num + " -> Movendo para o Bucket " + bIndex);
                        buttons[posAtual].setStyle("-fx-border-color: purple; -fx-border-width: 3;");

                        // Cria um novo botão visual dentro do Bucket
                        Button btnB = new Button(String.valueOf(num));
                        btnB.setMinWidth(40);
                        btnB.setMinHeight(40);
                        btnB.setFont(new Font(12));
                        btnB.setStyle("-fx-border-color: blue; -fx-border-width: 2;");

                        int offsetX = 10 + (visualBuckets.get(bIndex).size() * 45);
                        int offsetY = startY + (bIndex * 65);
                        btnB.setLayoutX(offsetX);
                        btnB.setLayoutY(offsetY);

                        painel.getChildren().add(btnB);
                        visualBuckets.get(bIndex).add(btnB);
                        dataBuckets.get(bIndex).add(num);
                    });

                    Thread.sleep(700);

                    Platform.runLater(() -> buttons[posAtual].setStyle(""));
                }

                // Ordenar cada bucket e recolocar no vetor original
                destacarLinha(16);
                Thread.sleep(700);
                int indexVetor = 0;

                destacarLinha(17);
                Thread.sleep(700);
                for (int i = 0; i < numBuckets; i++) {
                    destacarLinha(19);
                    Thread.sleep(700);

                    // Ordena o balde atual
                    Collections.sort(dataBuckets.get(i));

                    int currentBucketIndex = i;
                    Platform.runLater(() -> {
                        textDistribuicao.setText("Ordenando o Bucket " + currentBucketIndex);
                        for(int k = 0; k < visualBuckets.get(currentBucketIndex).size(); k++) {
                            visualBuckets.get(currentBucketIndex).get(k).setText(String.valueOf(dataBuckets.get(currentBucketIndex).get(k)));
                            visualBuckets.get(currentBucketIndex).get(k).setStyle("-fx-border-color: orange; -fx-border-width: 2;");
                        }
                    });
                    Thread.sleep(800);

                    destacarLinha(20);
                    Thread.sleep(500);
                    for (int j = 0; j < dataBuckets.get(i).size(); j++) {
                        destacarLinha(22);
                        Thread.sleep(400);

                        int num = dataBuckets.get(i).get(j);
                        int finalIndexVetor = indexVetor;
                        int finalJ = j;

                        Platform.runLater(() -> {
                            textDistribuicao.setText("Movendo " + num + " do Bucket " + currentBucketIndex + " de volta para a posição " + finalIndexVetor);
                            buttons[finalIndexVetor].setText(String.valueOf(num));
                            buttons[finalIndexVetor].setStyle("-fx-border-color: green; -fx-border-width: 3;");
                            visualBuckets.get(currentBucketIndex).get(finalJ).setDisable(true); // Desativa no balde após devolver
                        });

                        destacarLinha(23);
                        Thread.sleep(400);
                        indexVetor++;

                        Platform.runLater(() -> buttons[finalIndexVetor].setStyle(""));
                    }
                }

                Platform.runLater(() -> {
                    textDistribuicao.setText("Ordenação finalizada com sucesso!");
                    buttonComecar.setDisable(false);
                    for (Button button : buttons) {
                        button.setStyle("-fx-background-color: lightgreen; -fx-border-color: darkgreen; -fx-border-width: 2;");
                        button.setDisable(true);
                    }
                });

                return null;
            }
        };

        Thread thread = new Thread(task);
        thread.start();
    }

    private void destacarLinha(int linha) {
        String[] linhas = BucketSortCode.split("\n");
        StringBuilder linhaDestaque = new StringBuilder();

        for(int i=0; i < linhas.length; i++) {
            if(i == linha)
                linhaDestaque.append("==> ").append(linhas[i]).append("\n");
            else
                linhaDestaque.append(linhas[i]).append("\n");
        }

        String linhaFinal = linhaDestaque.toString();
        Platform.runLater(() -> textArea.setText(linhaFinal));
    }
}