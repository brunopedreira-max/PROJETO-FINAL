package com.example.projetofinal.dao;

import android.content.ContentValues;
import android.database.Cursor;

import com.example.projetofinal.database.DBHelper;
import com.example.projetofinal.model.Evento;

import java.util.ArrayList;
import java.util.List;

public class EventoDao {

    private final DBHelper dbHelper;

    public EventoDao(DBHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    public long inserir(Evento evento) {
        return dbHelper.getWritableDatabase().insert("evento", null, valores(evento));
    }

    public Evento buscarPorId(long idEvento) {
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id_evento, nome_evento, local_evento, data_evento "
                        + "FROM evento WHERE id_evento = ?",
                new String[]{String.valueOf(idEvento)});
        try {
            return cursor.moveToFirst() ? montar(cursor) : null;
        } finally {
            cursor.close();
        }
    }

    public List<Evento> listar() {
        List<Evento> lista = new ArrayList<>();
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id_evento, nome_evento, local_evento, data_evento "
                        + "FROM evento ORDER BY data_evento", null);
        while (cursor.moveToNext()) {
            lista.add(montar(cursor));
        }
        cursor.close();
        return lista;
    }

    public int atualizar(Evento evento) {
        return dbHelper.getWritableDatabase().update("evento", valores(evento),
                "id_evento = ?", new String[]{String.valueOf(evento.getIdEvento())});
    }

    public int excluir(long idEvento) {
        return dbHelper.getWritableDatabase().delete("evento",
                "id_evento = ?", new String[]{String.valueOf(idEvento)});
    }

    private ContentValues valores(Evento evento) {
        ContentValues valores = new ContentValues();
        valores.put("nome_evento", evento.getNomeEvento());
        valores.put("local_evento", evento.getLocalEvento());
        valores.put("data_evento", evento.getDataEvento());
        return valores;
    }

    private Evento montar(Cursor cursor) {
        return new Evento(
                cursor.getLong(0),
                cursor.getString(1),
                cursor.getString(2),
                cursor.getString(3));
    }
}

