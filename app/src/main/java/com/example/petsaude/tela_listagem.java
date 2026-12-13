package com.example.petsaude;

import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petsaude.adapter.VacinaAdapter;
import com.example.petsaude.dao.VacinaDAO;
import com.example.petsaude.model.Vacina;

import java.util.List;

public class tela_listagem extends AppCompatActivity {

    private RecyclerView rvVacinas;
    private TextView tvListaVazia;
    private VacinaDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_listagem);

        dao = new VacinaDAO(this);

        rvVacinas = findViewById(R.id.rvVacinas);
        tvListaVazia = findViewById(R.id.tvListaVazia);

        Button btnNovaVacina = findViewById(R.id.btnNovaVacina);
        Button btnVoltar = findViewById(R.id.btnVoltar);

        rvVacinas.setLayoutManager(
                new LinearLayoutManager(this)
        );

        btnNovaVacina.setOnClickListener(v -> {

            Intent intent = new Intent(
                    this, tela_cadastro.class
            );

            startActivity(intent);
        });

        btnVoltar.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarVacinas();
    }

    private void carregarVacinas() {

        try {

            List<Vacina> vacinas = dao.listar();

            tvListaVazia.setText("Nenhuma vacina cadastrada.");

            if (vacinas.isEmpty()) {

                tvListaVazia.setVisibility(View.VISIBLE);
                rvVacinas.setVisibility(View.GONE);

            } else {

                tvListaVazia.setVisibility(View.GONE);
                rvVacinas.setVisibility(View.VISIBLE);
            }

            VacinaAdapter adapter = new VacinaAdapter(
                    vacinas,
                    new VacinaAdapter.OnVacinaClickListener() {

                        @Override
                        public void onEditar(Vacina vacina) {
                            editarVacina(vacina);
                        }

                        @Override
                        public void onExcluir(Vacina vacina) {
                            confirmarExclusao(vacina);
                        }
                    }
            );

            rvVacinas.setAdapter(adapter);

        } catch (SQLiteException e) {

            Log.e("PetSaude", "Erro ao listar vacinas", e);

            rvVacinas.setVisibility(View.GONE);
            tvListaVazia.setVisibility(View.VISIBLE);
            tvListaVazia.setText("Erro ao carregar vacinas.");

            Toast.makeText(
                    this,
                    "Erro ao carregar vacinas.",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void editarVacina(Vacina vacina) {

        Intent intent = new Intent(
                this, tela_cadastro.class
        );

        intent.putExtra("id_vacina", vacina.getId());

        startActivity(intent);
    }

    private void confirmarExclusao(Vacina vacina) {

        new AlertDialog.Builder(this)
                .setTitle("Excluir vacina")
                .setMessage(
                        "Deseja excluir a vacina de "
                                + vacina.getNomePet() + "?"
                )
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Excluir", (dialog, which) ->
                        excluirVacina(vacina)
                )
                .show();
    }

    private void excluirVacina(Vacina vacina) {

        try {

            int excluidos = dao.excluir(vacina.getId());

            String mensagem = excluidos > 0
                    ? "Vacina excluída com sucesso!"
                    : "Registro não encontrado.";

            Toast.makeText(
                    this,
                    mensagem,
                    Toast.LENGTH_SHORT
            ).show();

            carregarVacinas();

        } catch (SQLiteException e) {

            Log.e("PetSaude", "Erro ao excluir vacina", e);

            Toast.makeText(
                    this,
                    "Erro ao excluir vacina.",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    @Override
    protected void onDestroy() {
        dao.fechar();
        super.onDestroy();
    }
}