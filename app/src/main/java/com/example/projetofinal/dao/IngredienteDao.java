package com.example.projetofinal.dao;

import android.content.ContentValues;
import android.database.Cursor;

import com.example.projetofinal.database.DBHelper;
import com.example.projetofinal.model.Ingrediente;

import java.util.ArrayList;
import java.util.List;

public class IngredienteDao {

    private final DBHelper dbHelper;

    public IngredienteDao(DBHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    public long inserir(Ingrediente ingrediente) {
        return dbHelper.getWritableDatabase().insert("ingrediente", null, valores(ingrediente));
    }

    public Ingrediente buscarPorId(long idIngrediente) {
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id_ingrediente, nome, unidade_medida, custo_unitario "
                        + "FROM ingrediente WHERE id_ingrediente = ?",
                new String[]{String.valueOf(idIngrediente)});
        try {
            return cursor.moveToFirst() ? montar(cursor) : null;
        } finally {
            cursor.close();
        }
    }

    public Ingrediente buscarPorNome(String nome) {
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id_ingrediente, nome, unidade_medida, custo_unitario "
                        + "FROM ingrediente WHERE nome = ?",
                new String[]{nome});
        try {
            return cursor.moveToFirst() ? montar(cursor) : null;
        } finally {
            cursor.close();
        }
    }

    public List<Ingrediente> listar() {
        List<Ingrediente> lista = new ArrayList<>();
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id_ingrediente, nome, unidade_medida, custo_unitario "
                        + "FROM ingrediente ORDER BY nome", null);
        while (cursor.moveToNext()) {
            lista.add(montar(cursor));
        }
        cursor.close();
        return lista;
    }

    public int atualizar(Ingrediente ingrediente) {
        return dbHelper.getWritableDatabase().update("ingrediente", valores(ingrediente),
                "id_ingrediente = ?",
                new String[]{String.valueOf(ingrediente.getIdIngrediente())});
    }

    public int excluir(long idIngrediente) {
        return dbHelper.getWritableDatabase().delete("ingrediente",
                "id_ingrediente = ?", new String[]{String.valueOf(idIngrediente)});
    }

    private ContentValues valores(Ingrediente ingrediente) {
        ContentValues valores = new ContentValues();
        valores.put("nome", ingrediente.getNome());
        valores.put("unidade_medida", ingrediente.getUnidadeMedida());
        valores.put("custo_unitario", ingrediente.getCustoUnitario());
        return valores;
    }

    private Ingrediente montar(Cursor cursor) {
        return new Ingrediente(
                cursor.getLong(0),
                cursor.getString(1),
                cursor.getString(2),
                cursor.getDouble(3));
    }
}
