package com.example.projetofinal.dao;

import android.content.ContentValues;
import android.database.Cursor;

import com.example.projetofinal.database.DBHelper;
import com.example.projetofinal.model.Orcamento;

import java.util.ArrayList;
import java.util.List;

public class OrcamentoDao {

    private final DBHelper dbHelper;

    public OrcamentoDao(DBHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    public long inserir(Orcamento orcamento) {
        return dbHelper.getWritableDatabase().insert("orcamento", null, valores(orcamento));
    }

    public Orcamento buscarPorId(long idOrcamento) {
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id_orcamento, id_evento, valor_orcado "
                        + "FROM orcamento WHERE id_orcamento = ?",
                new String[]{String.valueOf(idOrcamento)});
        try {
            return cursor.moveToFirst() ? montar(cursor) : null;
        } finally {
            cursor.close();
        }
    }

    public Orcamento buscarPorEvento(long idEvento) {
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id_orcamento, id_evento, valor_orcado "
                        + "FROM orcamento WHERE id_evento = ?",
                new String[]{String.valueOf(idEvento)});
        try {
            return cursor.moveToFirst() ? montar(cursor) : null;
        } finally {
            cursor.close();
        }
    }

    public List<Orcamento> listar() {
        List<Orcamento> lista = new ArrayList<>();
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id_orcamento, id_evento, valor_orcado "
                        + "FROM orcamento ORDER BY id_orcamento", null);
        while (cursor.moveToNext()) {
            lista.add(montar(cursor));
        }
        cursor.close();
        return lista;
    }

    public int atualizar(Orcamento orcamento) {
        return dbHelper.getWritableDatabase().update("orcamento", valores(orcamento),
                "id_orcamento = ?", new String[]{String.valueOf(orcamento.getIdOrcamento())});
    }

    public int excluir(long idOrcamento) {
        return dbHelper.getWritableDatabase().delete("orcamento",
                "id_orcamento = ?", new String[]{String.valueOf(idOrcamento)});
    }

    private ContentValues valores(Orcamento orcamento) {
        ContentValues valores = new ContentValues();
        valores.put("id_evento", orcamento.getIdEvento());
        valores.put("valor_orcado", orcamento.getValorOrcado());
        return valores;
    }

    private Orcamento montar(Cursor cursor) {
        return new Orcamento(
                cursor.getLong(0),
                cursor.getLong(1),
                cursor.getDouble(2));
    }
}
