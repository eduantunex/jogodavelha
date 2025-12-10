package org.example.jogodavelha;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private Label vezjogador;

    @FXML
    private Label winText;

    @FXML
    private Button button1;

    @FXML
    private Button button2;

    @FXML
    private Button button3;

    @FXML
    private Button button4;

    @FXML
    private Button button5;

    @FXML
    private Button button6;

    @FXML
    private Button button7;

    @FXML
    private Button button8;

    @FXML
    private Button button9;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }


    Boolean vez = true;
    Integer jogadorX = 0;
    Integer jogadorO = 0;

    public String vezJogador(){
        String a;
        if (vez == true){
            a = "X";
        } else {
            a = "O";
        }
        return a;
    }
    public void setQuadrado(Button quadrado, Integer valor) {
        if (quadrado.getText().equals("")) {
            quadrado.setText(vezJogador());
            if (vez == true) {
                jogadorX += valor;
            } else if (vez == false) {
                jogadorO += valor;
            }
            vez = !vez;
            vezjogador.setText("É a vez do jogador " + vezJogador());
        }
    }

    private final List<Integer> numeros = Arrays.asList(
            1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000
    );

    private final List<Integer> somasVencedoras = Arrays.asList(
            111, 111000, 111000000, 1001001, 10010010, 100100100, 100010001, 1010100
    );

    public void resetPoints(){
        jogadorX = 0;
        jogadorO = 0;
    }
    public void verVencedor(){
        if (somasVencedoras.contains(jogadorX)){
            winText.setText("JOGADOR X VENCEU");
            vez = !vez;
            resetPoints();
        } else if (somasVencedoras.contains(jogadorO)){
            winText.setText("JOGADOR O VENCEU");
            resetPoints();
        } else {
            for (int a : numeros){
                if (somasVencedoras.contains(jogadorX - a) ){
                    winText.setText("JOGADOR X VENCEU");
                    vez = !vez;
                    resetPoints();
                }
                for (int b: numeros){
                    if (somasVencedoras.contains(jogadorX -a - b)) {
                        winText.setText("JOGADOR X VENCEU");
                        vez = !vez;
                        resetPoints();
                    }
                    for (int c: numeros){
                        if (somasVencedoras.contains(jogadorX -a - b - c)) {
                            winText.setText("JOGADOR X VENCEU");
                            vez = !vez;
                            resetPoints();
                        }
                    }
                }
            }
            for (int a : numeros){
                if (somasVencedoras.contains(jogadorO - a) ){
                    winText.setText("JOGADOR O VENCEU");
                    resetPoints();
                }
                for (int b: numeros){
                    if (somasVencedoras.contains(jogadorO - a - b)) {
                        winText.setText("JOGADOR O VENCEU");
                        resetPoints();
                    }
                    for (int c: numeros){
                        if (somasVencedoras.contains(jogadorO - a - b - c)) {
                            winText.setText("JOGADOR O VENCEU");
                            resetPoints();
                        }
                    }
                }
            }
        }

    }


    @FXML
    protected void obutton1(){setQuadrado(button1, 1); verVencedor();}

    @FXML
    protected void obutton2(){setQuadrado(button2, 10); verVencedor();}

    @FXML
    protected void obutton3(){setQuadrado(button3, 100); verVencedor();}

    @FXML
    protected void obutton4(){setQuadrado(button4, 1000); verVencedor();}

    @FXML
    protected void obutton5(){setQuadrado(button5, 10000); verVencedor();}

    @FXML
    protected void obutton6(){setQuadrado(button6, 100000); verVencedor();}

    @FXML
    protected void obutton7(){setQuadrado(button7, 1000000); verVencedor();}

    @FXML
    protected void obutton8(){setQuadrado(button8, 10000000); verVencedor();}

    @FXML
    protected void obutton9(){setQuadrado(button9, 100000000); verVencedor();}

    @FXML
    protected void onReset(){
        button1.setText("");
        button2.setText("");
        button3.setText("");
        button4.setText("");
        button5.setText("");
        button6.setText("");
        button7.setText("");
        button8.setText("");
        button9.setText("");
        winText.setText("");
        vezjogador.setText("É a vez do jogador X");
        jogadorX = 0;
        jogadorO = 0;
    }
}

