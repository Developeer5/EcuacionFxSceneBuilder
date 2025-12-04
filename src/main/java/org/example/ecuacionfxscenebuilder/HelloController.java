package org.example.ecuacionfxscenebuilder;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML private Label lblMensaje;
    @FXML private TextField txtA;
    @FXML private TextField txtB;
    @FXML private TextField txtC;
    @FXML private TextField txtX1;
    @FXML private TextField txtX2;

    @FXML
    protected void btnCalcularClick() {
        lblMensaje.setText("");

        if(txtA.getText().isEmpty()) {
            lblMensaje.setText("Debes ingresar el valor de A");
            txtA.requestFocus();
            return;
        }

        if(txtB.getText().isEmpty()) {
            lblMensaje.setText("Debes ingresar el valor de B");
            txtB.requestFocus();
            return;
        }

        if(txtC.getText().isEmpty()) {
            lblMensaje.setText("Debes ingresar el valor de C");
            txtC.requestFocus();
            return;
        }

        //Validar si los valores A, B, C son numéricos
        if(!esNumero(txtA.getText()) || !esNumero(txtB.getText()) || !esNumero(txtC.getText())) {
            lblMensaje.setText("A, B y C deben ser valores numéricos");
            return;
        }

        //Creo el objeto ecuacion
        double A = Double.parseDouble(txtA.getText());
        double B = Double.parseDouble(txtB.getText());
        double C = Double.parseDouble(txtC.getText());

        Ecuacion ec1 = new Ecuacion(A, B, C);
        ec1.calcular();

        if (!ec1.getError().isEmpty()) {
            lblMensaje.setText(ec1.getError());
            return;
        }

        txtX1.setText(ec1.getX1().toString());
        txtX2.setText(ec1.getX2().toString());
    }

    @FXML
    protected void btnNuevoClick() {
        lblMensaje.setText("");
        txtA.clear();
        txtB.clear();
        txtC.clear();
        txtX1.clear();
        txtX2.clear();
        txtA.requestFocus();
    }

    private boolean esNumero(String valor){
        return valor.matches("-?\\d+(\\.\\d+)?");
    }
}
