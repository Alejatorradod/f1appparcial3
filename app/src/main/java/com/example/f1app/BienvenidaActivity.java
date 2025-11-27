package com.example.f1app;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class BienvenidaActivity extends AppCompatActivity {

    private static final int SPLASH_TIMEOUT = 2000; // 2 segundos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bienvenida);

        // Abrir LoginActivity después de 2 segundos
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(BienvenidaActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // Cerrar la pantalla de bienvenida
            }
        }, SPLASH_TIMEOUT);
    }
}
