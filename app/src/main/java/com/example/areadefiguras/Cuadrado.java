package com.example.areadefiguras;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Cuadrado extends AppCompatActivity {
    private Button btnLimpiar,btnCalcular,btnRegresar;
    private EditText edtLado;
    TextView lblResultado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cuadrado);
//inicializar las variables
        edtLado = findViewById(R.id.edtLado);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnRegresar = findViewById(R.id.btnRegresar);
        lblResultado = findViewById(R.id.lblResultado);

        btnCalcular.setOnClickListener(v -> {

            if (edtLado.getText().toString().isEmpty()) {
                edtLado.setError("Ingresa el lado");

            }else{
                double lado = Double.parseDouble(edtLado.getText().toString());
                double area = lado * lado;
                lblResultado.setText("Resultado: "+area);
            }


        });

        btnLimpiar.setOnClickListener(v -> {
            edtLado.setText("");
            lblResultado.setText("");
        });

        btnRegresar.setOnClickListener(v -> {
            finish();
        });
    }
}