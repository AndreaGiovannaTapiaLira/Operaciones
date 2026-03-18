package com.example.operaciones;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Label lblResultado;
    @FXML
    private TextField txtNumero1;
    @FXML
    private TextField txtNumero2;

    @FXML
    protected void onSumarClick() {
        double numero1 = Double.parseDouble(txtNumero1.getText());
        double numero2 = Double.parseDouble(txtNumero2.getText());
        double resultado = numero1 + numero2;
        lblResultado.setText("El resultado es: " + resultado);
        if (numero1 == 0){
            lblResultado.setText("No se puede introducir el 0... Ingresa de nuevo");
            return;
        }
        if (numero2 == 0){
            lblResultado.setText("No se puede introducir el 0... Ingresa de nuevo");
            return;
        }
    }
    @FXML
    protected void onRestarClick() {
        double numero1 = Double.parseDouble(txtNumero1.getText());
        double numero2 = Double.parseDouble(txtNumero2.getText());
        double resultado = numero1 - numero2;
        lblResultado.setText("El resultado es: " + resultado);
        if (numero1 == 0){
            lblResultado.setText("No se puede introducir el 0... Ingresa de nuevo");
            return;
        }
        if (numero2 == 0){
            lblResultado.setText("No se puede introducir el 0... Ingresa de nuevo");
            return;
        }
    }
    @FXML
    protected void onMultiplicarClick() {
        double numero1 = Double.parseDouble(txtNumero1.getText());
        double numero2 = Double.parseDouble(txtNumero2.getText());
        double resultado = numero1 * numero2;
        lblResultado.setText("El resultado es: " + resultado);
        if (numero1 == 0){
            lblResultado.setText("No se puede introducir el 0... Ingresa de nuevo");
            return;
        }
        if (numero2 == 0){
            lblResultado.setText("No se puede introducir el 0... Ingresa de nuevo");
            return;
        }
    }
    @FXML
    protected void onDivisionClick() {
        double numero1 = Double.parseDouble(txtNumero1.getText());
        double numero2 = Double.parseDouble(txtNumero2.getText());
        double resultado = numero1 / numero2;
        lblResultado.setText("El resultado es: " + resultado);
        if (numero1 == 0){
            lblResultado.setText("No se puede introducir el 0... Ingresa de nuevo");
            return;
        }
        if (numero2 == 0){
            lblResultado.setText("No se puede introducir el 0... Ingresa de nuevo");
            return;
        }
    }

}
