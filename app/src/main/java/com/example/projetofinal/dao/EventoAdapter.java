package com.example.projetofinal.dao;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projetofinal.R;
import com.example.projetofinal.model.Evento;

import java.util.ArrayList;
import java.util.List;

public class EventoAdapter extends RecyclerView.Adapter<EventoAdapter.EventoViewHolder> {

    private final List<Evento> eventos;

    public EventoAdapter(List<Evento> eventos) {
        this.eventos = new ArrayList<>(eventos);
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
        holder.txtNomeEvento.setText(evento.getNomeEvento());
        holder.txtLocalEvento.setText(evento.getLocalEvento());
        holder.txtDataEvento.setText(evento.getDataEvento());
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

        EventoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNomeEvento = itemView.findViewById(R.id.txtNomeEvento);
            txtLocalEvento = itemView.findViewById(R.id.txtLocalEvento);
            txtDataEvento = itemView.findViewById(R.id.txtDataEvento);
        }
    }
}
