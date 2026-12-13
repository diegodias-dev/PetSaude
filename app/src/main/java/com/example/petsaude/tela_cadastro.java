package com.example.petsaude;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

public class tela_cadastro extends AppCompatActivity {

    private EditText edtNomePet;
    private EditText edtNomeVacina;
    private EditText edtDataAplicacao;
    private EditText edtProximaDose;
    private EditText edtObservacao;

    private Button btnSalvarVacina;
    private Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_cadastro);

        inicializarComponentes();
        configurarEventos();
    }

    // Conecta os componentes XML ao Java
    private void inicializarComponentes() {

        edtNomePet = findViewById(R.id.edtNomePet);
        edtNomeVacina = findViewById(R.id.edtNomeVacina);
        edtDataAplicacao = findViewById(R.id.edtDataAplicacao);
        edtProximaDose = findViewById(R.id.edtProximaDose);
        edtObservacao = findViewById(R.id.edtObservacao);

        btnSalvarVacina = findViewById(R.id.btnSalvarVacina);
        btnVoltar = findViewById(R.id.btnVoltar);
    }

    // Configura os eventos de clique
    private void configurarEventos() {

        edtDataAplicacao.setOnClickListener(v -> {
            abrirCalendario(edtDataAplicacao);
        });

        edtProximaDose.setOnClickListener(v -> {
            abrirCalendario(edtProximaDose);
        });

        btnSalvarVacina.setOnClickListener(v -> {
            salvarVacina();
        });

        btnVoltar.setOnClickListener(v -> {
            finish();
        });
    }

    // Abre o calendário para selecionar uma data
    private void abrirCalendario(EditText campo) {

        Calendar calendario = Calendar.getInstance();

        int ano = calendario.get(Calendar.YEAR);
        int mes = calendario.get(Calendar.MONTH);
        int dia = calendario.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePicker = new DatePickerDialog(
                this,
                (view, anoSelecionado, mesSelecionado, diaSelecionado) -> {

                    String data = String.format(
                            Locale.getDefault(),
                            "%02d/%02d/%04d",
                            diaSelecionado,
                            mesSelecionado + 1,
                            anoSelecionado
                    );

                    campo.setText(data);
                },
                ano,
                mes,
                dia
        );

        datePicker.show();
    }

    // Captura os dados do formulário
    private void salvarVacina() {

        String nomePet = edtNomePet.getText().toString().trim();

        String nomeVacina = edtNomeVacina.getText().toString().trim();

        String dataAplicacao = edtDataAplicacao.getText().toString();

        String proximaDose = edtProximaDose.getText().toString();

        String observacao = edtObservacao.getText().toString().trim();

        // A integração com SQLite será realizada
        // na próxima etapa do projeto.

        Toast.makeText(
                this,
                "Banco de dados ainda não implementado.",
                Toast.LENGTH_SHORT
        ).show();
    }
}