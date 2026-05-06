package com.example.areadefiguras;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Triangulo extends AppCompatActivity {
 EditText edtAltura,edtBase;
 TextView lblresultado2;
 Button btnCalcular,btnLimpiar,btnRegresar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_triangulo);

        edtAltura = findViewById(R.id.edtAltura);
        edtBase = findViewById(R.id.edtBase);
        lblresultado2 = findViewById(R.id.lblresultado2);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnRegresar = findViewById(R.id.btnRegresar);

        btnCalcular.setOnClickListener(v ->{
            double altura = Double.parseDouble(edtAltura.getText().toString());
            double base = Double.parseDouble(edtBase.getText().toString());

            double area = (base*altura)/2;

            lblresultado2.setText("Resultado: "+area);

        });
        btnLimpiar.setOnClickListener(v ->{
            edtBase.setText("");
            edtAltura.setText("");
            lblresultado2.setText("");

        });
        btnRegresar.setOnClickListener(v ->{
            finish();
        });

    }
}