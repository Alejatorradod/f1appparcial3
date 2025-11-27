package com.example.f1app;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class TemaF1Activity extends AppCompatActivity {

    ImageButton btnMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tema_f1);

        btnMenu = findViewById(R.id.btnMenu);

        // Regresa al menú
        btnMenu.setOnClickListener(v -> finish());
    }
}

