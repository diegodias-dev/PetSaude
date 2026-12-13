package com.example.petsaude;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnCadastrar = findViewById(R.id.btnCadastrarVacina);
        Button btnVerVacinas = findViewById(R.id.btnVerVacinas);

        btnCadastrar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, tela_cadastro.class);
            startActivity(intent);
        });

        btnVerVacinas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, tela_listagem.class);
            startActivity(intent);
        });
    }
}