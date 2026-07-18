package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText txtPantalla;
    private double primerNumero = 0;
    private String operacion = "";
    private boolean nuevaOperacion = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtPantalla = findViewById(R.id.txtPantalla);

        // IDs de los botones numéricos y punto
        int[] idBotones = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnPunto
        };

        View.OnClickListener oyenteNumeros = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button boton = (Button) v;
                String textoBoton = boton.getText().toString();
                String textoPantalla = txtPantalla.getText().toString();

                if (nuevaOperacion) {
                    if (textoBoton.equals(".")) {
                        txtPantalla.setText("0.");
                    } else {
                        txtPantalla.setText(textoBoton);
                    }
                    nuevaOperacion = false;
                } else {
                    if (textoBoton.equals(".") && textoPantalla.contains(".")) {
                        return; // Evita poner doble punto
                    }
                    if (textoPantalla.equals("0") && !textoBoton.equals(".")) {
                        txtPantalla.setText(textoBoton);
                    } else {
                        txtPantalla.append(textoBoton);
                    }
                }
            }
        };

        // Asignar el oyente a todos los números
        for (int id : idBotones) {
            findViewById(id).setOnClickListener(oyenteNumeros);
        }

        // IDs de los botones de operación
        findViewById(R.id.btnSumar).setOnClickListener(v -> prepararOperacion("+"));
        findViewById(R.id.btnRestar).setOnClickListener(v -> prepararOperacion("-"));
        findViewById(R.id.btnMultiplicar).setOnClickListener(v -> prepararOperacion("*"));
        findViewById(R.id.btnDividir).setOnClickListener(v -> prepararOperacion("/"));

        // Botón limpiar (C)
        findViewById(R.id.btnC).setOnClickListener(v -> {
            txtPantalla.setText("0");
            primerNumero = 0;
            operacion = "";
            nuevaOperacion = true;
        });

        // Botón borrar último dígito (DEL)
        findViewById(R.id.btnBorrar).setOnClickListener(v -> {
            String texto = txtPantalla.getText().toString();
            if (texto.length() > 1) {
                txtPantalla.setText(texto.substring(0, texto.length() - 1));
            } else {
                txtPantalla.setText("0");
                nuevaOperacion = true;
            }
        });

        // Botón porcentaje (%)
        findViewById(R.id.btnPorcentaje).setOnClickListener(v -> {
            double valor = Double.parseDouble(txtPantalla.getText().toString());
            txtPantalla.setText(String.valueOf(valor / 100));
            nuevaOperacion = true;
        });

        // Botón igual (=)
        findViewById(R.id.btnIgual).setOnClickListener(v -> calcularResultado());
    }

    private void prepararOperacion(String op) {
        primerNumero = Double.parseDouble(txtPantalla.getText().toString());
        operacion = op;
        nuevaOperacion = true;
    }

    private void calcularResultado() {
        if (operacion.isEmpty()) return;

        double segundoNumero = Double.parseDouble(txtPantalla.getText().toString());
        double resultado = 0;

        switch (operacion) {
            case "+": resultado = primerNumero + segundoNumero; break;
            case "-": resultado = primerNumero - segundoNumero; break;
            case "*": resultado = primerNumero * segundoNumero; break;
            case "/":
                if (segundoNumero != 0) {
                    resultado = primerNumero / segundoNumero;
                } else {
                    txtPantalla.setText("Error");
                    operacion = "";
                    nuevaOperacion = true;
                    return;
                }
                break;
        }

        if (resultado % 1 == 0) {
            txtPantalla.setText(String.valueOf((int) resultado));
        } else {
            txtPantalla.setText(String.valueOf(resultado));
        }

        operacion = "";
        nuevaOperacion = true;
    }
}