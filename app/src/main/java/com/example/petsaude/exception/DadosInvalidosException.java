package com.example.petsaude.exception;

/**
 * Exceção utilizada quando os dados de uma
 * vacina são inválidos.
 */
public class DadosInvalidosException extends Exception {

    /**
     * Cria uma exceção com a mensagem do erro.
     *
     * @param mensagem Descrição do erro encontrado.
     */
    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}