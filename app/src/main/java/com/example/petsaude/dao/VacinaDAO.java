package com.example.petsaude.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.petsaude.database.DatabaseHelper;
import com.example.petsaude.model.Vacina;

import java.util.ArrayList;
import java.util.List;

/**
 * Responsável pelas operações CRUD das vacinas.
 */
public class VacinaDAO {

    private final DatabaseHelper helper;

    /**
     * Inicializa o DAO.
     *
     * @param context Contexto do aplicativo.
     */
    public VacinaDAO(Context context) {
        helper = new DatabaseHelper(
                context.getApplicationContext()
        );
    }

    /**
     * Cadastra uma vacina.
     *
     * @param vacina Dados da vacina.
     * @return ID do registro cadastrado.
     */
    public long cadastrar(Vacina vacina) {

        SQLiteDatabase db = helper.getWritableDatabase();

        return db.insertOrThrow(
                DatabaseHelper.TABELA_VACINAS,
                null,
                criarValores(vacina)
        );
    }

    /**
     * Lista todas as vacinas cadastradas.
     *
     * @return Lista de vacinas.
     */
    public List<Vacina> listar() {

        List<Vacina> vacinas = new ArrayList<>();

        SQLiteDatabase db = helper.getReadableDatabase();

        try (Cursor cursor = db.query(
                DatabaseHelper.TABELA_VACINAS,
                null,
                null,
                null,
                null,
                null,
                "id DESC"
        )) {

            while (cursor.moveToNext()) {
                vacinas.add(converterCursor(cursor));
            }
        }

        return vacinas;
    }

    /**
     * Busca uma vacina pelo ID.
     *
     * @param id Identificador do registro.
     * @return Vacina encontrada ou null.
     */
    public Vacina buscarPorId(int id) {

        SQLiteDatabase db = helper.getReadableDatabase();

        try (Cursor cursor = db.query(
                DatabaseHelper.TABELA_VACINAS,
                null,
                "id = ?",
                new String[]{String.valueOf(id)},
                null,
                null,
                null
        )) {

            if (cursor.moveToFirst()) {
                return converterCursor(cursor);
            }
        }

        return null;
    }

    /**
     * Atualiza uma vacina cadastrada.
     *
     * @param vacina Dados atualizados.
     * @return Quantidade de registros alterados.
     */
    public int editar(Vacina vacina) {

        SQLiteDatabase db = helper.getWritableDatabase();

        return db.update(
                DatabaseHelper.TABELA_VACINAS,
                criarValores(vacina),
                "id = ?",
                new String[]{String.valueOf(vacina.getId())}
        );
    }

    /**
     * Exclui uma vacina pelo ID.
     *
     * @param id Identificador do registro.
     * @return Quantidade de registros excluídos.
     */
    public int excluir(int id) {

        SQLiteDatabase db = helper.getWritableDatabase();

        return db.delete(
                DatabaseHelper.TABELA_VACINAS,
                "id = ?",
                new String[]{String.valueOf(id)}
        );
    }

    // Prepara os dados para salvar no SQLite.
    private ContentValues criarValores(Vacina vacina) {

        ContentValues valores = new ContentValues();

        valores.put("nome_tutor", vacina.getNomeTutor());
        valores.put("nome_pet", vacina.getNomePet());
        valores.put("microchip", vacina.getMicrochip());
        valores.put("nome_vacina", vacina.getNomeVacina());
        valores.put("data_aplicacao", vacina.getDataAplicacao());
        valores.put("proxima_dose", vacina.getProximaDose());
        valores.put("observacao", vacina.getObservacao());

        return valores;
    }

    // Transforma um registro do SQLite em objeto Vacina.
    private Vacina converterCursor(Cursor cursor) {

        Vacina vacina = new Vacina();

        vacina.setId(cursor.getInt(
                cursor.getColumnIndexOrThrow("id")));

        vacina.setNomeTutor(cursor.getString(
                cursor.getColumnIndexOrThrow("nome_tutor")));

        vacina.setNomePet(cursor.getString(
                cursor.getColumnIndexOrThrow("nome_pet")));

        vacina.setMicrochip(cursor.getString(
                cursor.getColumnIndexOrThrow("microchip")));

        vacina.setNomeVacina(cursor.getString(
                cursor.getColumnIndexOrThrow("nome_vacina")));

        vacina.setDataAplicacao(cursor.getString(
                cursor.getColumnIndexOrThrow("data_aplicacao")));

        vacina.setProximaDose(cursor.getString(
                cursor.getColumnIndexOrThrow("proxima_dose")));

        vacina.setObservacao(cursor.getString(
                cursor.getColumnIndexOrThrow("observacao")));

        return vacina;
    }

    /**
     * Fecha a conexão com o banco.
     */
    public void fechar() {
        helper.close();
    }
}