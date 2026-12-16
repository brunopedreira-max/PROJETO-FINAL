package com.example.projetofinal.dao;

import android.content.ContentValues;
import android.database.Cursor;

import com.example.projetofinal.database.DBHelper;
import com.example.projetofinal.model.EventoIngrediente;

import java.util.ArrayList;
import java.util.List;

public class EventoIngredienteDao {

    private final DBHelper dbHelper;

    public EventoIngredienteDao(DBHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    public long inserir(EventoIngrediente item) {
        ContentValues valores = new ContentValues();
        valores.put("id_evento", item.getIdEvento());
        valores.put("id_ingrediente", item.getIdIngrediente());
        valores.put("quantidade", item.getQuantidade());
        return dbHelper.getWritableDatabase().insert("evento_ingrediente", null, valores);
    }

    public EventoIngrediente buscar(long idEvento, long idIngrediente) {
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id_evento, id_ingrediente, quantidade FROM evento_ingrediente "
                        + "WHERE id_evento = ? AND id_ingrediente = ?",
                new String[]{String.valueOf(idEvento), String.valueOf(idIngrediente)});
        try {
            return cursor.moveToFirst() ? montar(cursor) : null;
        } finally {
            cursor.close();
        }
    }

    public List<EventoIngrediente> listarPorEvento(long idEvento) {
        List<EventoIngrediente> lista = new ArrayList<>();
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id_evento, id_ingrediente, quantidade FROM evento_ingrediente "
                        + "WHERE id_evento = ? ORDER BY id_ingrediente",
                new String[]{String.valueOf(idEvento)});
        while (cursor.moveToNext()) {
            lista.add(montar(cursor));
        }
        cursor.close();
        return lista;
    }

    public int atualizarQuantidade(long idEvento, long idIngrediente, double quantidade) {
        ContentValues valores = new ContentValues();
        valores.put("quantidade", quantidade);
        return dbHelper.getWritableDatabase().update("evento_ingrediente", valores,
                "id_evento = ? AND id_ingrediente = ?",
                new String[]{String.valueOf(idEvento), String.valueOf(idIngrediente)});
    }

    public int excluir(long idEvento, long idIngrediente) {
        return dbHelper.getWritableDatabase().delete("evento_ingrediente",
                "id_evento = ? AND id_ingrediente = ?",
                new String[]{String.valueOf(idEvento), String.valueOf(idIngrediente)});
    }

    private EventoIngrediente montar(Cursor cursor) {
        return new EventoIngrediente(
                cursor.getLong(0),
                cursor.getLong(1),
                cursor.getDouble(2));
    }
}