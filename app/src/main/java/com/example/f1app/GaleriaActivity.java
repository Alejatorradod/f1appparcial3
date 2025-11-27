package com.example.f1app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class GaleriaActivity extends AppCompatActivity {

    private Button btnVolver;
    private Button btnSeleccionar1, btnSeleccionar2; // agregar hasta btnSeleccionar10

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_galeria);

        // Botón Volver
        btnVolver = findViewById(R.id.btnVolver);
        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish(); // Regresa al menú
            }
        });

        // Botones Seleccionar
        btnSeleccionar1 = findViewById(R.id.btnSeleccionar1);
        btnSeleccionar1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(GaleriaActivity.this, "Producto 1 seleccionado", Toast.LENGTH_SHORT).show();
            }
        });

        btnSeleccionar2 = findViewById(R.id.btnSeleccionar2);
        btnSeleccionar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(GaleriaActivity.this, "Producto 2 seleccionado", Toast.LENGTH_SHORT).show();
            }
        });

        // Repetir lo mismo para btnSeleccionar3 ... btnSeleccionar10
    }
}


