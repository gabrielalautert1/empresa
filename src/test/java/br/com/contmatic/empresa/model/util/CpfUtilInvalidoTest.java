
package br.com.contmatic.empresa.model.util;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertThrows;

import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;

@RunWith(Parameterized.class)
public class CpfUtilInvalidoTest {

    private static final String MSG_INVALIDO = "O campo 'CPF' está inválido. Confira os números digitados";

    private final String cpf;

    public CpfUtilInvalidoTest(String cpf) {
        this.cpf = cpf;
    }

    @Parameters(name = "{0}")
    public static List<String> cpfsInvalidos() {
        return List.of("5299822472", "5299822472A", "11111111111", "52998224726");
    }

    @Test
    public void nao_deve_aceitar_cpf_invalido() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> CpfUtil.validar(cpf));

        assertThat(excecao.getMessage(), is(MSG_INVALIDO));
    }
}
