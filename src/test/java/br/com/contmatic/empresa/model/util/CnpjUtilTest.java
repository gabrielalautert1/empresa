
package br.com.contmatic.empresa.model.util;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

public class CnpjUtilTest {

    private static final String MSG_OBRIGATORIO = "O campo 'CNPJ' é de preenchimento obrigatório";

    private static final String MSG_CNPJ_INVALIDO = "O campo 'CNPJ' está inválido. Confira os números digitados";

    @Test
    public void deve_aceitar_cnpj_valido_somente_com_numeros() {
        assertThat(CnpjUtil.validar("11222333000181"), is("11222333000181"));
    }

    @Test
    public void deve_aceitar_cnpj_valido_com_pontuacao() {
        assertThat(CnpjUtil.validar("11.222.333/0001-81"), is("11222333000181"));
    }

    @Test
    public void deve_aceitar_cnpj_valido_com_primeiro_digito_verificador_zero() {
        assertThat(CnpjUtil.validar("10000008000101"), is("10000008000101"));
    }

    @Test
    public void deve_aceitar_cnpj_valido_com_segundo_digito_verificador_zero() {
        assertThat(CnpjUtil.validar("10000001000190"), is("10000001000190"));
    }

    @Test
    public void nao_deve_aceitar_cnpj_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> CnpjUtil.validar(null));
       assertThat(excecao.getMessage(), is(MSG_OBRIGATORIO));
    }

    @Test
    public void nao_deve_aceitar_cnpj_em_branco() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> CnpjUtil.validar("   "));
        assertThat(excecao.getMessage(), is(MSG_OBRIGATORIO));
    }

    @Test
    public void nao_deve_aceitar_cnpj_com_formato_invalido() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> CnpjUtil.validar("123"));
        assertThat(excecao.getMessage(), is(MSG_CNPJ_INVALIDO));
    }

    @Test
    public void nao_deve_aceitar_cnpj_com_todos_os_digitos_iguais() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> CnpjUtil.validar("11111111111111"));
        assertThat(excecao.getMessage(), is(MSG_CNPJ_INVALIDO));
    }

    @Test
    public void nao_deve_aceitar_cnpj_com_digitos_verificadores_incorretos() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> CnpjUtil.validar("11222333000180"));
        assertThat(excecao.getMessage(), is(MSG_CNPJ_INVALIDO));
    }
}
