package org.example.coutingsortanimado;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class CountingSort extends Application
{
    private AnchorPane painel;
    private Button buttonComecar;
    private Button[] buttons;
    private TextArea textArea;

    //colocar o codigo do couting sort aqui
    private static final String CountingSortCode = """
            public void countingSort()
            {
                int[] vetorContagem = new int[maiorNumero + 1];
                int[] vetorSaida = new int[buttons.length];
                for(int i=0; i < vetorContagem.length; i++)
                    vetorContagem[i] = 0;
                //calcular as frequencias dos numeros
                for(int i=0; i < buttons.length; i++)
                {
                    int num = getNumero(i);
                    vetorContagem[num]++;
                }
                //calcular a soma acumulada
                for(int i=1; i < vetorContagem.length; i++)
                    vetorContagem[i] = vetorContagem[i] + vetorContagem[i-1];
                //ordenar os numero no vetor de saida
                for(int i = buttons.length-1; i >= 0; i--)
                {
                    int num = getNumero(i);
                    int pos = vetorContagem[num] - 1;
                    vetorSaida[pos] = num;
                    vetorContagem[num]--;
                }
            }
            """;


    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("Counting Sort");
        painel = new AnchorPane();

        //criando botao para comecar a animacao
        buttonComecar = new Button();
        buttonComecar.setText("Começar");
        buttonComecar.setLayoutX(350);
        buttonComecar.setLayoutY(20);
        buttonComecar.setFont(new Font(14)); //tamanho da font
        buttonComecar.setMinWidth(180); //largura minima
        painel.getChildren().add(buttonComecar); //adiciona o botao na tela

        //criando vetor de botoes para representar a ordenacao
        buttons = new Button[15];
        Text textVetor = new Text("Vetor Desordenado:");
        textVetor.setFont(new Font(14));
        textVetor.setLayoutX(10);
        textVetor.setLayoutY(90);
        desenharBotoes(painel, buttons, 100); //colocando o botoes na tela
        addNumVetor(); //colocando valores aletorios nos botoes

        //criando texto para informacao do codigo
        Text textInfoCodigo = new Text("Código sendo executado:");
        textInfoCodigo.setFont(new Font(18));
        textInfoCodigo.setStyle("-fx-font-weight: bold;");
        textInfoCodigo.setLayoutX(950);
        textInfoCodigo.setLayoutY(80);
        painel.getChildren().add(textInfoCodigo);

        //codigo do counting sort para mostrar na tela durante a animacao
        textArea = new TextArea(CountingSortCode);
        textArea.setLayoutX(950);
        textArea.setLayoutY(90);
        textArea.setPrefWidth(500);
        textArea.setPrefHeight(600);
        textArea.setEditable(false); //impede que edite o texto
        textArea.setStyle("-fx-font-size: 14;");

        painel.getChildren().addAll(textArea, textVetor);

        buttonComecar.setOnAction(event -> {
            buttonComecar.setDisable(true);
            countingSort();
        });

        stage.setOnCloseRequest(event -> {
            Principal principal = new Principal();

            try
            {
                principal.start(new Stage());
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        });

        //rendenizacao e dimensao do segundo painel na tela
        Scene scene = new Scene(painel, 1500, 900);
        stage.setScene(scene);
        stage.show();
    }

    //metodo que coloca os botoes na tela
    private void desenharBotoes(AnchorPane painel, Button[] buttons, int posY)
    {
        int i = 0, size = buttons.length, posX = 10;

        while(i < size)
        {
            buttons[i] = new Button();
            buttons[i].setLayoutX(posX); //posicao horizontal
            buttons[i].setLayoutY(posY); //posicao vertical
            buttons[i].setMinWidth(50); //largura minima
            buttons[i].setMinHeight(50); //altura minima
            buttons[i].setFont(new Font(14)); //tamanho da font
            painel.getChildren().add(buttons[i]);

            Text text = new Text(String.valueOf(i));
            text.setFont(new Font(12));
            text.setLayoutX(posX + 20);
            text.setLayoutY(posY + 65);
            painel.getChildren().add(text);

            posX = posX + 55; //espacamento entre os botoes
            i++;
        }
    }

    //metodo que coloca os numeros nos botoes
    public void addNumVetor()
    {
        int num, i = 0, size = buttons.length;
        Random random = new Random();

        while(i < size)
        {
            num = random.nextInt(1, 16); //gera numeros de 0
            buttons[i].setText(Integer.toString(num));
            i++;
        }
    }

    //pegando os numeros dos botoes
    private int getNumero(int pos)
    {
        return Integer.parseInt(buttons[pos].getText());
    }

    //metodo que descobre o maior valor do vetor
    private int getMaiorNumero()
    {
        int maior = getNumero(0);

        for(int i=1; i < buttons.length; i++)
        {
            if(getNumero(i) > maior)
                maior = getNumero(i);
        }

        return maior;
    }

    //metodo que faz a ordenacao do counting sort
    private void countingSort()
    {
        //criando um texto para mostrar o vetor de frenquecia
        Text textFreq = new Text("Vetor Frenquência:");
        textFreq.setFont(new Font(14));
        textFreq.setLayoutX(10);
        textFreq.setLayoutY(200);

        //criando um texto para mostrar o vetor de saida dos numeros
        Text textSaida = new Text("Vetor Saída:");
        textSaida.setFont(new Font(14));
        textSaida.setLayoutX(10);
        textSaida.setLayoutY(300);

        //criando texto para mostrar as informações gerais
        Text textInfoGeral = new Text("Informações gerais:");
        textInfoGeral.setFont(new Font(18));
        textInfoGeral.setStyle("-fx-font-weight: bold;");
        textInfoGeral.setLayoutX(10);
        textInfoGeral.setLayoutY(420);

        //criando um texto para mostrar a frenquencia e o numero do vetor de contagem
        Text textContagem = new Text("Contagem frequência: pos = 0 | Número = 0");
        textContagem.setFont(new Font(16));
        textContagem.setLayoutX(10);
        textContagem.setLayoutY(440);

        //criando texto para mostrar indice da soma acumulada
        Text textFreqAcumulada = new Text("Frenquência acumulada: Valor = 0");
        textFreqAcumulada.setFont(new Font(16));
        textFreqAcumulada.setLayoutX(10);
        textFreqAcumulada.setLayoutY(460);

        //criando texto para mostrar a saida da ordenacao
        Text textSaidaOrdenada = new Text("Saída ordenada: Indice = 0 | Número = 0 | Posição = 0");
        textSaidaOrdenada.setFont(new Font(16));
        textSaidaOrdenada.setLayoutX(10);
        textSaidaOrdenada.setLayoutY(480);

        painel.getChildren().addAll(textInfoGeral, textContagem, textFreqAcumulada, textSaidaOrdenada);

        int maiorNumero = getMaiorNumero();

        Button[] buttonsCont = new Button[maiorNumero + 1];
        Button[] buttonsSaida = new Button[buttons.length];

        //criando e adicionando os vetores de contagem e saida na tela
        desenharBotoes(painel, buttonsCont, 210);
        desenharBotoes(painel, buttonsSaida, 310);
        painel.getChildren().addAll(textFreq, textSaida);

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                //metodo que destaca a linha
                destacarLinha(2);
                Thread.sleep(700);
                int[] vetorContagem = new int[maiorNumero + 1];

                destacarLinha(3);
                Thread.sleep(700);
                int[] vetorSaida = new int[buttons.length];

                destacarLinha(4);
                Thread.sleep(700);
                for(int i=0; i < vetorContagem.length; i++)
                    vetorContagem[i] = 0;


                destacarLinha(5);
                Thread.sleep(700);
                Platform.runLater(() -> {
                    for(Button buttonCont : buttonsCont)
                        buttonCont.setText("0");
                    for(Button buttonSaida : buttonsSaida)
                        buttonSaida.setText(""); //deixando todos os botoes de saida vazios
                });

                //calcular as frequencias dos numeros
                destacarLinha(7);
                Thread.sleep(300);
                for(int i=0; i < buttons.length; i++)
                {
                    destacarLinha(9);
                    Thread.sleep(300);
                    int num = getNumero(i);

                    destacarLinha(10);
                    Thread.sleep(300);
                    vetorContagem[num]++;

                    int posAtual = i;

                    Platform.runLater(() -> {
                        textContagem.setText("Contagem frequência: pos = "+ posAtual + " | Número = "+num);
                        buttons[posAtual].setStyle("-fx-border-color: purple; -fx-border-width: 3;");
                        buttonsCont[num].setStyle("-fx-border-color: blue; -fx-border-width: 3;");
                        buttonsCont[num].setText(Integer.toString(vetorContagem[num]));
                    });

                    Thread.sleep(700);

                    Platform.runLater(() -> {
                        buttons[posAtual].setStyle("");
                        buttonsCont[num].setStyle("");
                    });
                }

                //calcular a soma acumulada
                destacarLinha(13);
                Thread.sleep(700);
                for(int i=1; i < vetorContagem.length; i++)
                {
                    Thread.sleep(700);
                    destacarLinha(14);
                    //fazer soma de frenquencia (contagem)
                    vetorContagem[i] = vetorContagem[i] + vetorContagem[i-1];
                    int posAtual = i;
                    int valorContagem = vetorContagem[i];

                    //atualizar mensagem do acumulado e cor no vetor de contagem
                    Platform.runLater(() -> {
                        textFreqAcumulada.setText("Frenquência acumulada: Valor = "+ valorContagem);
                        buttonsCont[posAtual].setStyle("-fx-border-color: purple; -fx-border-width: 3;");
                        buttonsCont[posAtual].setText(Integer.toString(vetorContagem[posAtual]));
                    });

                    Thread.sleep(700);

                    //retirando a cor
                    Platform.runLater(() -> {
                        buttonsCont[posAtual].setStyle("");
                    });
                }

                //ordenar os numero no vetor de saida
                destacarLinha(16);
                Thread.sleep(700);
                for(int i = buttons.length - 1; i >= 0; i--)
                {
                    destacarLinha(18);
                    Thread.sleep(700);
                    int num = getNumero(i);

                    destacarLinha(19);
                    Thread.sleep(700);
                    int pos = vetorContagem[num] - 1;

                    destacarLinha(20);
                    Thread.sleep(700);
                    vetorSaida[pos] = num;

                    destacarLinha(21);
                    Thread.sleep(700);
                    vetorContagem[num]--;

                    int indiceAtual = i, freqFinal = vetorContagem[num];

                    Platform.runLater(() -> {
                        textSaidaOrdenada.setText("Saída ordenada: Indice = "+indiceAtual+" | Número = "+num+" | Posição = "+pos);
                        buttons[indiceAtual].setStyle("-fx-border-color: purple; -fx-border-width: 3;");
                        buttonsSaida[pos].setStyle("-fx-border-color: green; -fx-border-width: 3;");
                        buttonsSaida[pos].setText(Integer.toString(num));
                        buttonsCont[num].setStyle("-fx-border-color: blue; -fx-border-width: 3;");
                        buttonsCont[num].setText(Integer.toString(freqFinal));
                    });

                    Thread.sleep(700);

                    Platform.runLater(() -> {
                        buttons[indiceAtual].setStyle("");
                        buttonsCont[num].setStyle("");
                        buttonsSaida[pos].setStyle("");
                    });
                }

                Platform.runLater(() -> {
                    for(Button buttonSaida : buttonsSaida)
                        buttonSaida.setDisable(true);
                    for(Button buttonCont : buttonsCont)
                        buttonCont.setDisable(true);

                    buttonComecar.setDisable(false);

                    for(Button button: buttons)
                        button.setDisable(true);

                    Text textFinal = new Text("Ordenação finalizada!");
                    textFinal.setFont(new Font(18));
                    textFinal.setStyle("-fx-font-weight: bold;");
                    textFinal.setLayoutX(730);
                    textFinal.setLayoutY(600);

                    painel.getChildren().add(textFinal);
                });

                return null;
            }
        };

        Thread thread = new Thread(task);
        thread.start();
    }

    private void destacarLinha(int linha)
    {
        String[] linhas = CountingSortCode.split("\n");
        StringBuilder linhaDestaque = new StringBuilder();

        for(int i=0; i < linhas.length; i++)
        {
            if(i == linha)
                linhaDestaque.append("==>").append(linhas[i]).append("\n");
            else
                linhaDestaque.append(linhas[i]).append("\n");
        }

        String linhaFinal = linhaDestaque.toString();
        Platform.runLater(() -> textArea.setText(linhaFinal));
    }
}
