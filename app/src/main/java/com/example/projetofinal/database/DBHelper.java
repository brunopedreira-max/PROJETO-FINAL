package com.example.projetofinal.database;

import android.content.Context;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase;
public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "barbearia.db", null, 1);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE evento ("
                + "id_evento INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome_evento TEXT NOT NULL CHECK(length(nome_evento) <= 100),"
                + "local_evento TEXT NOT NULL CHECK(length(local_evento) <= 150),"
                + "data_evento TEXT NOT NULL"
                + ")");

        db.execSQL("CREATE TABLE orcamento ("
                + "id_orcamento INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "id_evento INTEGER NOT NULL UNIQUE,"
                + "valor_orcado REAL NOT NULL CHECK(valor_orcado >= 0),"
                + "FOREIGN KEY(id_evento) REFERENCES evento(id_evento) ON DELETE CASCADE"
                + ")");

        db.execSQL("CREATE TABLE ingrediente ("
                + "id_ingrediente INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL UNIQUE COLLATE NOCASE CHECK(length(nome) <= 100),"
                + "unidade_medida TEXT NOT NULL CHECK(unidade_medida IN ('kg', 'g', 'L', 'mL', 'un')),"
                + "custo_unitario REAL NOT NULL CHECK(custo_unitario >= 0)"
                + ")");

        db.execSQL("CREATE TABLE evento_ingrediente ("
                + "id_evento INTEGER NOT NULL,"
                + "id_ingrediente INTEGER NOT NULL,"
                + "quantidade REAL NOT NULL CHECK(quantidade > 0),"
                + "PRIMARY KEY (id_evento, id_ingrediente),"
                + "FOREIGN KEY(id_evento) REFERENCES evento(id_evento) ON DELETE CASCADE,"
                + "FOREIGN KEY(id_ingrediente) REFERENCES ingrediente(id_ingrediente) ON DELETE RESTRICT"
                + ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versaoAntiga, int versaoNova) {
        db.execSQL("DROP TABLE IF EXISTS evento");
        db.execSQL("DROP TABLE IF EXISTS orcamento");
        db.execSQL("DROP TABLE IF EXISTS ingrediente");
        db.execSQL("DROP TABLE IF EXISTS evento_ingrediente");
        onCreate(db);
    }
}