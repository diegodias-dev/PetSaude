package com.example.petsaude.validator;

import com.example.petsaude.model.Vacina;
import com.example.petsaude.exception.DadosInvalidosException;

import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/**
 * Responsável pela validação dos dados da vacina.
 */
public class VacinaValidator {

    /**
     * Verifica os campos obrigatórios e as datas.
     *
     * @param vacina Vacina que será validada.
     * @throws DadosInvalidosException Se os dados forem inválidos.
     */
    public static void validar(Vacina vacina)
            throws DadosInvalidosException {

        if (vacina == null) {
            throw new DadosInvalidosException("Vacina inválida.");
        }

        if (campoVazio(vacina.getNomeTutor())) {
            throw new DadosInvalidosException("Informe o nome do tutor.");
        }

        if (campoVazio(vacina.getNomePet())) {
            throw new DadosInvalidosException("Informe o nome do pet.");
        }

        if (campoVazio(vacina.getNomeVacina())) {
            throw new DadosInvalidosException("Informe o nome da vacina.");
        }

        if (campoVazio(vacina.getDataAplicacao())) {
            throw new DadosInvalidosException("Informe a data da aplicação.");
        }

        if (campoVazio(vacina.getProximaDose())) {
            throw new DadosInvalidosException("Informe a próxima dose.");
        }

        Date aplicacao = converterData(vacina.getDataAplicacao());
        Date proximaDose = converterData(vacina.getProximaDose());

        if (proximaDose.before(aplicacao)) {
            throw new DadosInvalidosException(
                    "A próxima dose não pode ser anterior à aplicação."
            );
        }
    }

    private static boolean campoVazio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }

    private static Date converterData(String data)
            throws DadosInvalidosException {

        SimpleDateFormat formato = new SimpleDateFormat(
                "dd/MM/yyyy", new Locale("pt", "BR")
        );

        formato.setLenient(false);

        if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) {
            throw new DadosInvalidosException(
                    "Utilize o formato DD/MM/AAAA."
            );
        }

        try {
            return formato.parse(data);
        } catch (ParseException e) {
            throw new DadosInvalidosException("Informe uma data válida.");
        }
    }
}