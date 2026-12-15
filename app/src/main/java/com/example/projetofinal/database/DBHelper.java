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
        db.execSQL("CREATE TABLE cliente ("
                + "idcliente INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL CHECK(length(nome) <= 50) COLLATE NOCASE,"
                + "telefone TEXT NOT NULL CHECK(length(telefone) <= 20)"
                + ")");

        db.execSQL("CREATE TABLE corte("
                + "idcorte INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nomecorte TEXT NOT NULL UNIQUE COLLATE NOCASE"
                + ")");

        db.execSQL("CREATE TABLE agendamento ("
                + "idagendamento INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "idcliente INTEGER NOT NULL,"
                + "idcorte INTEGER NOT NULL,"
                + "status TEXT NOT NULL DEFAULT 'Agendado' CHECK(status IN('Agendado', 'Concluído', 'Cancelado')),"
                + "preco REAL NOT NULL CHECK (preco >= 0),"
                + "data_criacao TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),"
                + "data_agendamento TEXT,"
                + "FOREIGN KEY(idcliente) REFERENCES cliente(idcliente),"
                + "FOREIGN KEY(idcorte) REFERENCES corte(idcorte)"
                + ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versaoAntiga, int versaoNova) {
        db.execSQL("DROP TABLE IF EXISTS agendamento");
        db.execSQL("DROP TABLE IF EXISTS corte");
        db.execSQL("DROP TABLE IF EXISTS cliente");
        onCreate(db);
    }
}