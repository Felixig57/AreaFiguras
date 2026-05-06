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

public class Circulo extends AppCompatActivity {
    EditText edtRadio;
    TextView lblResultado;
    Button btnCalcular, btnLimpiar, btnRegresar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_circulo);
        edtRadio = findViewById(R.id.edtRadio);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnRegresar = findViewById(R.id.btnRegresar);
        lblResultado = findViewById(R.id.lblResultado);

        btnCalcular.setOnClickListener(v -> {
            if(edtRadio.getText().toString().isEmpty()){
                edtRadio.setError("Ingresa Radio !!!");
            }else{
                double radio = Double.parseDouble(edtRadio.getText().toString());
                double area = Math.PI * radio * radio;
                lblResultado.setText("Resultado: "+area);
            }

        });

        btnLimpiar.setOnClickListener(v -> {
            edtRadio.setText("");
            lblResultado.setText("");
        });

        btnRegresar.setOnClickListener(v -> {
            finish();
        });
    }
}