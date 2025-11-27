package com.example.f1app;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class QuienesSomosActivity extends AppCompatActivity {
    ImageButton btnMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quienes_somos);

        btnMenu = findViewById(R.id.btnMenu);
        btnMenu.setOnClickListener(v -> finish());
    }
}
