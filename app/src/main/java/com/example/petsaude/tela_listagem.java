package com.example.petsaude;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class tela_listagem extends AppCompatActivity {

    private RecyclerView rvVacinas;
    private TextView tvListaVazia;

    private Button btnNovaVacina;
    private Button btnVoltar;

    private List<String[]> listaVacinas;
    private VacinaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_listagem);

        inicializarComponentes();
        carregarVacinas();
        configurarRecyclerView();
        configurarEventos();
        atualizarListaVazia();
    }

    // Conecta os componentes XML ao Java
    private void inicializarComponentes() {

        rvVacinas = findViewById(R.id.rvVacinas);
        tvListaVazia = findViewById(R.id.tvListaVazia);

        btnNovaVacina = findViewById(R.id.btnNovaVacina);
        btnVoltar = findViewById(R.id.btnVoltar);
    }

    // Dados temporários para testar a listagem
    private void carregarVacinas() {

        listaVacinas = new ArrayList<>();

        listaVacinas.add(new String[]{
                "Thor",
                "Antirrábica",
                "13/12/2027"
        });

        listaVacinas.add(new String[]{
                "Mel",
                "V10",
                "20/01/2027"
        });

        listaVacinas.add(new String[]{
                "Bob",
                "Antirrábica",
                "15/02/2027"
        });
    }

    // Configura a RecyclerView
    private void configurarRecyclerView() {

        rvVacinas.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new VacinaAdapter(listaVacinas);

        rvVacinas.setAdapter(adapter);
    }

    // Configura os botões
    private void configurarEventos() {

        btnNovaVacina.setOnClickListener(v -> {

            Intent intent = new Intent(
                    tela_listagem.this,
                    tela_cadastro.class
            );

            startActivity(intent);
        });

        btnVoltar.setOnClickListener(v -> {
            finish();
        });
    }

    // Exibe mensagem quando a lista estiver vazia
    private void atualizarListaVazia() {

        if (listaVacinas.isEmpty()) {

            tvListaVazia.setVisibility(View.VISIBLE);
            rvVacinas.setVisibility(View.GONE);

        } else {

            tvListaVazia.setVisibility(View.GONE);
            rvVacinas.setVisibility(View.VISIBLE);
        }
    }

    // Solicita confirmação antes de excluir
    private void confirmarExclusao(String[] vacina) {

        new AlertDialog.Builder(this)
                .setTitle("Excluir vacina")
                .setMessage(
                        "Deseja realmente excluir esta vacina?"
                )
                .setPositiveButton("Excluir", (dialog, which) -> {

                    int posicao = listaVacinas.indexOf(vacina);

                    if (posicao != -1) {

                        listaVacinas.remove(posicao);

                        adapter.notifyItemRemoved(posicao);

                        atualizarListaVazia();

                        Toast.makeText(
                                this,
                                "Vacina excluída da lista",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    // Adapter temporário da RecyclerView
    private class VacinaAdapter extends
            RecyclerView.Adapter<VacinaAdapter.VacinaViewHolder> {

        private final List<String[]> vacinas;

        public VacinaAdapter(List<String[]> vacinas) {
            this.vacinas = vacinas;
        }

        @NonNull
        @Override
        public VacinaViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent,
                int viewType) {

            View view = LayoutInflater
                    .from(parent.getContext())
                    .inflate(
                            R.layout.item_vacina,
                            parent,
                            false
                    );

            return new VacinaViewHolder(view);
        }

        @Override
        public void onBindViewHolder(
                @NonNull VacinaViewHolder holder,
                int position) {

            String[] vacina = vacinas.get(position);

            holder.tvNomePetCard.setText(vacina[0]);

            holder.tvNomeVacinaCard.setText(vacina[1]);

            holder.tvProximaDoseCard.setText(
                    "Próxima dose: " + vacina[2]
            );

            // Botão editar
            holder.tvEditar.setOnClickListener(v -> {

                Toast.makeText(
                        tela_listagem.this,
                        "Edição será integrada ao SQLite",
                        Toast.LENGTH_SHORT
                ).show();
            });

            // Botão excluir
            holder.tvExcluir.setOnClickListener(v -> {
                confirmarExclusao(vacina);
            });
        }

        @Override
        public int getItemCount() {
            return vacinas.size();
        }

        // Componentes de cada cartão
        class VacinaViewHolder extends RecyclerView.ViewHolder {

            TextView tvNomePetCard;
            TextView tvNomeVacinaCard;
            TextView tvProximaDoseCard;
            TextView tvEditar;
            TextView tvExcluir;

            public VacinaViewHolder(@NonNull View itemView) {

                super(itemView);

                tvNomePetCard = itemView.findViewById(
                        R.id.tvNomePetCard
                );

                tvNomeVacinaCard = itemView.findViewById(
                        R.id.tvNomeVacinaCard
                );

                tvProximaDoseCard = itemView.findViewById(
                        R.id.tvProximaDoseCard
                );

                tvEditar = itemView.findViewById(
                        R.id.tvEditar
                );

                tvExcluir = itemView.findViewById(
                        R.id.tvExcluir
                );
            }
        }
    }
}