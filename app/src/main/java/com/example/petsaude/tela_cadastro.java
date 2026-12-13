package com.example.petsaude;

import android.app.DatePickerDialog;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petsaude.dao.VacinaDAO;
import com.example.petsaude.model.Vacina;
import com.example.petsaude.validator.VacinaValidator;
import com.example.petsaude.exception.DadosInvalidosException;

import java.util.Calendar;
import java.util.Locale;

public class tela_cadastro extends AppCompatActivity {

    private EditText edtNomeTutor;
    private EditText edtNomePet;
    private EditText edtMicrochip;
    private EditText edtNomeVacina;
    private EditText edtDataAplicacao;
    private EditText edtProximaDose;
    private EditText edtObservacao;

    private Button btnSalvarVacina;
    private Button btnVoltar;

    private VacinaDAO dao;
    private int idVacina = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_cadastro);

        dao = new VacinaDAO(this);

        inicializarComponentes();
        configurarEventos();

        idVacina = getIntent().getIntExtra("id_vacina", -1);

        if (idVacina != -1) {

            TextView titulo = findViewById(R.id.txtTituloCadastro);

            titulo.setText("Editar vacina");
            btnSalvarVacina.setText("Salvar alterações");

            if (savedInstanceState == null) {
                carregarVacina();
            }
        }
    }

    private void inicializarComponentes() {

        edtNomeTutor = findViewById(R.id.edtNomeTutor);
        edtNomePet = findViewById(R.id.edtNomePet);
        edtMicrochip = findViewById(R.id.edtMicrochip);
        edtNomeVacina = findViewById(R.id.edtNomeVacina);
        edtDataAplicacao = findViewById(R.id.edtDataAplicacao);
        edtProximaDose = findViewById(R.id.edtProximaDose);
        edtObservacao = findViewById(R.id.edtObservacao);

        btnSalvarVacina = findViewById(R.id.btnSalvarVacina);
        btnVoltar = findViewById(R.id.btnVoltar);
    }

    private void configurarEventos() {

        edtDataAplicacao.setOnClickListener(
                v -> abrirCalendario(edtDataAplicacao)
        );

        edtProximaDose.setOnClickListener(
                v -> abrirCalendario(edtProximaDose)
        );

        btnSalvarVacina.setOnClickListener(
                v -> salvarVacina()
        );

        btnVoltar.setOnClickListener(v -> finish());
    }

    private void abrirCalendario(EditText campo) {

        Calendar calendario = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, ano, mes, dia) -> {

                    String data = String.format(
                            Locale.US,
                            "%02d/%02d/%04d",
                            dia, mes + 1, ano
                    );

                    campo.setText(data);
                },
                calendario.get(Calendar.YEAR),
                calendario.get(Calendar.MONTH),
                calendario.get(Calendar.DAY_OF_MONTH)
        );

        dialog.show();
    }

    private void salvarVacina() {

        Vacina vacina = new Vacina();

        vacina.setId(idVacina);
        vacina.setNomeTutor(edtNomeTutor.getText().toString().trim());
        vacina.setNomePet(edtNomePet.getText().toString().trim());
        vacina.setMicrochip(edtMicrochip.getText().toString().trim());
        vacina.setNomeVacina(edtNomeVacina.getText().toString().trim());
        vacina.setDataAplicacao(edtDataAplicacao.getText().toString().trim());
        vacina.setProximaDose(edtProximaDose.getText().toString().trim());
        vacina.setObservacao(edtObservacao.getText().toString().trim());

        try {

            VacinaValidator.validar(vacina);

            if (idVacina == -1) {

                dao.cadastrar(vacina);

                Toast.makeText(
                        this,
                        "Vacina cadastrada com sucesso!",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                int alterados = dao.editar(vacina);

                if (alterados == 0) {
                    Toast.makeText(
                            this,
                            "Registro não encontrado.",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                Toast.makeText(
                        this,
                        "Vacina atualizada com sucesso!",
                        Toast.LENGTH_SHORT
                ).show();
            }

            finish();

        } catch (DadosInvalidosException e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();

        } catch (SQLiteException e) {

            Log.e("PetSaude", "Erro ao salvar vacina", e);

            Toast.makeText(
                    this,
                    "Erro ao salvar vacina.",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void carregarVacina() {

        try {

            Vacina vacina = dao.buscarPorId(idVacina);

            if (vacina == null) {

                Toast.makeText(
                        this,
                        "Vacina não encontrada.",
                        Toast.LENGTH_SHORT
                ).show();

                finish();
                return;
            }

            edtNomeTutor.setText(vacina.getNomeTutor());
            edtNomePet.setText(vacina.getNomePet());
            edtMicrochip.setText(vacina.getMicrochip());
            edtNomeVacina.setText(vacina.getNomeVacina());
            edtDataAplicacao.setText(vacina.getDataAplicacao());
            edtProximaDose.setText(vacina.getProximaDose());
            edtObservacao.setText(vacina.getObservacao());

        } catch (SQLiteException e) {

            Log.e("PetSaude", "Erro ao buscar vacina", e);

            Toast.makeText(
                    this,
                    "Erro ao carregar vacina.",
                    Toast.LENGTH_LONG
            ).show();

            finish();
        }
    }

    @Override
    protected void onDestroy() {
        dao.fechar();
        super.onDestroy();
    }
}