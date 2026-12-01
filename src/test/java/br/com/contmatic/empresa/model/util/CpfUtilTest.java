
package br.com.contmatic.empresa.model.util;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

public class CpfUtilTest {

    private static final String MSG_OBRIGATORIO = "O campo 'CPF' é de preenchimento obrigatório";

    @Test
    public void deve_aceitar_cpf_valido_somente_com_numeros() {
        assertThat(CpfUtil.validar("52998224725"), is("52998224725"));
    }

    @Test
    public void deve_aceitar_cpf_valido_com_pontuacao() {
        assertThat(CpfUtil.validar("529.982.247-25"), is("52998224725"));
    }

    @Test
    public void deve_aceitar_cpf_valido_com_primeiro_digito_verificador_zero() {
        assertThat(CpfUtil.validar("10000000108"), is("10000000108"));
    }

    @Test
    public void deve_aceitar_cpf_valido_com_segundo_digito_verificador_zero() {
        assertThat(CpfUtil.validar("10000000280"), is("10000000280"));
    }

    @Test
    public void nao_deve_aceitar_cpf_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> CpfUtil.validar(null));
        assertThat(excecao.getMessage(), is(MSG_OBRIGATORIO));
    }

    @Test
    public void nao_deve_aceitar_cpf_em_branco() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> CpfUtil.validar("   "));
        assertThat(excecao.getMessage(), is(MSG_OBRIGATORIO));
    }
}
