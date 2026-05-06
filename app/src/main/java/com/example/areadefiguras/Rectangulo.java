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

public class Rectangulo extends AppCompatActivity {
    EditText edtBase, edtAltura;
    Button btnCalcular, btnLimpiar, btnRegresar;
    TextView lblResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rectangulo);

        edtBase = findViewById(R.id.edtBase);
        edtAltura = findViewById(R.id.edtAltura);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnRegresar = findViewById(R.id.btnRegresar);
        lblResultado = findViewById(R.id.lblResultado);

        btnCalcular.setOnClickListener(v -> {

            if(edtAltura.getText().toString().isEmpty() || edtBase.getText().toString().isEmpty()){
                edtAltura.setError("Ingresa Altura");
                edtBase.setError("Ingresa Base");
            }else{

                double base = Double.parseDouble(edtBase.getText().toString());
                double altura = Double.parseDouble(edtAltura.getText().toString());
                double area = base * altura;
                lblResultado.setText("Resultado: "+area);
            }

        });

        btnLimpiar.setOnClickListener(v -> {
            edtBase.setText("");
            edtAltura.setText("");
            lblResultado.setText("");
        });

        btnRegresar.setOnClickListener(v -> {
            finish();
        });
    }
}