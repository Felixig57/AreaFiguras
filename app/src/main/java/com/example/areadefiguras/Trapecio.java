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

public class Trapecio extends AppCompatActivity {
    EditText edtBaseMayor, edtBaseMenor, edtAltura;
    Button btnCalcular, btnLimpiar, btnRegresar;
    TextView lblResultado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_trapecio);

        edtBaseMayor = findViewById(R.id.edtBaseMayor);
        edtBaseMenor = findViewById(R.id.edtBaseMenor);
        edtAltura = findViewById(R.id.edtAltura);

        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnRegresar = findViewById(R.id.btnRegresar);
        lblResultado = findViewById(R.id.lblResultado);

        btnCalcular.setOnClickListener(v -> {
            double baseMayor = Double.parseDouble(edtBaseMayor.getText().toString());
            double baseMenor = Double.parseDouble(edtBaseMenor.getText().toString());
            double altura = Double.parseDouble(edtAltura.getText().toString());

            double area = ((baseMayor + baseMenor) * altura) / 2;

            lblResultado.setText("Resultado: "+area);
        });

        btnLimpiar.setOnClickListener(v -> {
            edtBaseMayor.setText("");
            edtBaseMenor.setText("");
            edtAltura.setText("");
            lblResultado.setText("");
        });

        btnRegresar.setOnClickListener(v -> {
            finish();
        });
    }
}