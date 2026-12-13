package com.example.petsaude.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petsaude.R;
import com.example.petsaude.model.Vacina;

import java.util.List;

public class VacinaAdapter
        extends RecyclerView.Adapter<VacinaAdapter.ViewHolder> {

    private final List<Vacina> vacinas;
    private final OnVacinaClickListener listener;

    public interface OnVacinaClickListener {

        void onEditar(Vacina vacina);

        void onExcluir(Vacina vacina);
    }

    public VacinaAdapter(List<Vacina> vacinas,
                         OnVacinaClickListener listener) {

        this.vacinas = vacinas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_vacina, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        Vacina vacina = vacinas.get(position);

        holder.nomePet.setText(vacina.getNomePet());

        holder.nomeTutor.setText(
                "Tutor: " + vacina.getNomeTutor()
        );

        holder.microchip.setText(
                "Microchip: " + textoOpcional(vacina.getMicrochip())
        );

        holder.nomeVacina.setText(
                "Vacina: " + vacina.getNomeVacina()
        );

        holder.dataAplicacao.setText(
                "Aplicação: " + vacina.getDataAplicacao()
        );

        holder.proximaDose.setText(
                "Próxima dose: " + vacina.getProximaDose()
        );

        holder.observacao.setText(
                "Observação: " + textoOpcional(vacina.getObservacao())
        );

        holder.editar.setOnClickListener(
                v -> listener.onEditar(vacina)
        );

        holder.excluir.setOnClickListener(
                v -> listener.onExcluir(vacina)
        );
    }

    private String textoOpcional(String texto) {

        if (texto == null || texto.trim().isEmpty()) {
            return "Não informado";
        }

        return texto;
    }

    @Override
    public int getItemCount() {
        return vacinas.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView nomePet;
        TextView nomeTutor;
        TextView microchip;
        TextView nomeVacina;
        TextView dataAplicacao;
        TextView proximaDose;
        TextView observacao;
        TextView editar;
        TextView excluir;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            nomePet = itemView.findViewById(R.id.tvNomePetCard);
            nomeTutor = itemView.findViewById(R.id.tvNomeTutorCard);
            microchip = itemView.findViewById(R.id.tvMicrochipCard);
            nomeVacina = itemView.findViewById(R.id.tvNomeVacinaCard);
            dataAplicacao = itemView.findViewById(R.id.tvDataAplicacaoCard);
            proximaDose = itemView.findViewById(R.id.tvProximaDoseCard);
            observacao = itemView.findViewById(R.id.tvObservacaoCard);
            editar = itemView.findViewById(R.id.tvEditar);
            excluir = itemView.findViewById(R.id.tvExcluir);
        }
    }
}