package com.example.petsaude;

public class VacinaValidatorTeste {
}
package com.example.petsaude;

import com.example.petsaude.model.Vacina;
import com.example.petsaude.validator.VacinaValidator;
import com.example.petsaude.exception.DadosInvalidosException;

import org.junit.Test;

public class VacinaValidatorTest {

    // Cria uma vacina válida para utilizar nos testes.
    private Vacina criarVacinaValida() {

        return new Vacina(
                1,
                "Diego",
                "Thor",
                "963000123456789",
                "V10",
                "13/12/2026",
                "13/01/2027",
                "Primeira dose"
        );
    }

    // RF06 - Não permite nome do pet vazio.
    @Test(expected = DadosInvalidosException.class)
    public void testarNomePetVazio()
            throws DadosInvalidosException {

        Vacina vacina = criarVacinaValida();

        vacina.setNomePet("");

        VacinaValidator.validar(vacina);
    }

    // RF06 - Não permite nome da vacina vazio.
    @Test(expected = DadosInvalidosException.class)
    public void testarNomeVacinaVazio()
            throws DadosInvalidosException {

        Vacina vacina = criarVacinaValida();

        vacina.setNomeVacina("");

        VacinaValidator.validar(vacina);
    }

    // RF06 - Não permite próxima dose anterior à aplicação.
    @Test(expected = DadosInvalidosException.class)
    public void testarDataInvalida()
            throws DadosInvalidosException {

        Vacina vacina = criarVacinaValida();

        vacina.setProximaDose("01/12/2026");

        VacinaValidator.validar(vacina);
    }

    // RF06 - Permite dados válidos.
    @Test
    public void testarVacinaValida()
            throws DadosInvalidosException {

        Vacina vacina = criarVacinaValida();

        VacinaValidator.validar(vacina);
    }
}