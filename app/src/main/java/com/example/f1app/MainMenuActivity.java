package com.example.f1app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainMenuActivity extends AppCompatActivity {
    Button btnTema, btnMision, btnQuienes, btnGaleria, btnVideo, btnContacto, btnRedes, btnSimulacion, btnSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        btnTema = findViewById(R.id.btnTema);
        btnMision = findViewById(R.id.btnMision);
        btnQuienes = findViewById(R.id.btnQuienes);
        btnGaleria = findViewById(R.id.btnGaleria);
        btnVideo = findViewById(R.id.btnVideo);
        btnContacto = findViewById(R.id.btnContacto);
        btnRedes = findViewById(R.id.btnRedes);
        btnSimulacion = findViewById(R.id.btnSimulacion);
        btnSalir = findViewById(R.id.btnSalir);

        btnTema.setOnClickListener(v -> startActivity(new Intent(this, TemaF1Activity.class)));
        btnMision.setOnClickListener(v -> startActivity(new Intent(this, MisionVisionActivity.class)));
        btnQuienes.setOnClickListener(v -> startActivity(new Intent(this, QuienesSomosActivity.class)));
        btnGaleria.setOnClickListener(v -> startActivity(new Intent(this, GaleriaActivity.class)));
        btnVideo.setOnClickListener(v -> startActivity(new Intent(this, VideoActivity.class)));
        btnContacto.setOnClickListener(v -> startActivity(new Intent(this, ContactoActivity.class)));
        btnRedes.setOnClickListener(v -> startActivity(new Intent(this, RedesActivity.class)));
        btnSimulacion.setOnClickListener(v -> startActivity(new Intent(this, SimulacionActivity.class)));
        btnSalir.setOnClickListener(v -> {
            finishAffinity();
        });
    }
}
