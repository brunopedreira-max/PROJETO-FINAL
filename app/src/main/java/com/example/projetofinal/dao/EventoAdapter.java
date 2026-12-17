package com.example.projetofinal.dao;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projetofinal.R;
import com.example.projetofinal.model.Evento;

import java.util.ArrayList;
import java.util.List;

public class EventoAdapter extends RecyclerView.Adapter<EventoAdapter.EventoViewHolder> {

    public interface OpcoesListener {
        void aoEditar(Evento evento);

        void aoExcluir(Evento evento);
    }

    private static final int ID_EDITAR = 1;
    private static final int ID_EXCLUIR = 2;

    private final List<Evento> eventos;
    private final OpcoesListener listener;

    public EventoAdapter(List<Evento> eventos, OpcoesListener listener) {
        this.eventos = new ArrayList<>(eventos);
        this.listener = listener;
    }

    @NonNull
    @Override
    public EventoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_evento, parent, false);
        return new EventoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventoViewHolder holder, int position) {
        Evento evento = eventos.get(position);
        holder.txtNomeEvento.setText("#" + evento.getIdEvento() + " · " + evento.getNomeEvento());
        holder.txtLocalEvento.setText(evento.getLocalEvento());
        holder.txtDataEvento.setText(evento.getDataEvento());
        holder.txtOpcoes.setOnClickListener(v -> mostrarOpcoes(v, evento));
    }

    private void mostrarOpcoes(View ancora, Evento evento) {
        PopupMenu menu = new PopupMenu(ancora.getContext(), ancora);
        menu.getMenu().add(0, ID_EDITAR, 0, "Editar");
        menu.getMenu().add(0, ID_EXCLUIR, 1, "Excluir");
        menu.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == ID_EDITAR) {
                listener.aoEditar(evento);
            } else if (item.getItemId() == ID_EXCLUIR) {
                listener.aoExcluir(evento);
            }
            return true;
        });
        menu.show();
    }

    @Override
    public int getItemCount() {
        return eventos.size();
    }

    public void atualizar(List<Evento> novosEventos) {
        eventos.clear();
        eventos.addAll(novosEventos);
        notifyDataSetChanged();
    }

    static class EventoViewHolder extends RecyclerView.ViewHolder {

        final TextView txtNomeEvento;
        final TextView txtLocalEvento;
        final TextView txtDataEvento;
        final TextView txtOpcoes;

        EventoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNomeEvento = itemView.findViewById(R.id.txtNomeEvento);
            txtLocalEvento = itemView.findViewById(R.id.txtLocalEvento);
            txtDataEvento = itemView.findViewById(R.id.txtDataEvento);
            txtOpcoes = itemView.findViewById(R.id.txtOpcoes);
        }
    }
}
