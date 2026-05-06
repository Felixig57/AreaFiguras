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

public class Rombo extends AppCompatActivity {
    EditText edtDiagonalMayor, edtDiagonalMenor;
    Button btnCalcular, btnLimpiar, btnRegresar;
    TextView lblResultado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rombo);

        edtDiagonalMayor = findViewById(R.id.edtDiagonalMayor);
        edtDiagonalMenor = findViewById(R.id.edtDiagonalMenor);

        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnRegresar = findViewById(R.id.btnRegresar);
        lblResultado = findViewById(R.id.lblResultado);

        btnCalcular.setOnClickListener(v -> {
            double dMayor = Double.parseDouble(edtDiagonalMayor.getText().toString());
            double dMenor = Double.parseDouble(edtDiagonalMenor.getText().toString());

            double area = (dMayor * dMenor) / 2;
            lblResultado.setText("Resultado: "+area);
        });

        btnLimpiar.setOnClickListener(v -> {
            edtDiagonalMayor.setText("");
            edtDiagonalMenor.setText("");
            lblResultado.setText("");
        });

        btnRegresar.setOnClickListener(v -> {
            finish();
        });
    }
}