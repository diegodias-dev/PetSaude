package com.example.petsaude.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Gerencia o banco de dados SQLite do PetSaude.
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String NOME_BANCO = "petsaude.db";
    private static final int VERSAO_BANCO = 2;

    public static final String TABELA_VACINAS = "vacinas";

    public DatabaseHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO_BANCO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE vacinas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome_tutor TEXT NOT NULL, " +
                "nome_pet TEXT NOT NULL, " +
                "microchip TEXT, " +
                "nome_vacina TEXT NOT NULL, " +
                "data_aplicacao TEXT NOT NULL, " +
                "proxima_dose TEXT NOT NULL, " +
                "observacao TEXT" +
                ")";

        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        if (oldVersion < 2) {

            db.execSQL("ALTER TABLE vacinas ADD COLUMN " +
                    "nome_tutor TEXT NOT NULL DEFAULT ''");

            db.execSQL("ALTER TABLE vacinas ADD COLUMN " +
                    "microchip TEXT");
        }
    }
}