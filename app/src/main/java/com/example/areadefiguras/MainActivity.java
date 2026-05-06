package com.example.areadefiguras;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
//definicion de las variables
    private ImageButton  btnTriangulo,btnCuadrado,btnRectangulo,btnRombo,btnTrapecio,btnCirculo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //poner en uso las variables
        btnTriangulo = findViewById(R.id.btnTriangulo);
        btnCirculo = findViewById(R.id.btnCirculo);
        btnCuadrado = findViewById(R.id.btnCuadrado);
        btnRectangulo = findViewById(R.id.btnRectangulo);
        btnRombo = findViewById(R.id.btnRombo);
        btnTrapecio = findViewById(R.id.btnTrapecio);

        btnTriangulo.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, Triangulo.class));
        });

        btnCuadrado.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, Cuadrado.class));
        });

        btnRectangulo.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, Rectangulo.class));
        });

        btnRombo.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, Rombo.class));
        });

        btnTrapecio.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, Trapecio.class));
        });

        btnCirculo.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, Circulo.class));
        });
    }


}