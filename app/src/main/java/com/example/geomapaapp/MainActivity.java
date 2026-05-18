package com.example.geomapaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnLogin, btnMapa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnLogin = findViewById(R.id.btnLogin);
        btnMapa = findViewById(R.id.btnMapa);

        btnLogin.setOnClickListener(v -> {
            // Lógica de login vacía por ahora
        });

        btnMapa.setOnClickListener(v -> {
            // Abre la pantalla del mapa
            Intent intent = new Intent(MainActivity.this, MapaActivity.class);
            startActivity(intent);
        });
    }
}