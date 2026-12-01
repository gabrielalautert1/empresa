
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
public class CnpjUtilInvalidoTest {

    private static final String MSG_INVALIDO = "O campo 'CNPJ' está inválido. Confira os números digitados";

    private final String cnpj;

    public CnpjUtilInvalidoTest(String cnpj) {
        this.cnpj = cnpj;
    }

    @Parameters(name = "{0}")
    public static List<String> cnpjsInvalidos() {
        return List.of("1122233300018", "1122233300018A", "00000000000000", "11222333000182");
    }

    @Test
    public void nao_deve_aceitar_cnpj_invalido() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> CnpjUtil.validar(cnpj));
        assertThat(excecao.getMessage(), is(MSG_INVALIDO));
    }
}
