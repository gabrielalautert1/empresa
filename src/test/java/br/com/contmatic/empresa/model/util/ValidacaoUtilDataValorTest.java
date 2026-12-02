
package br.com.contmatic.empresa.model.util;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.Test;

public class ValidacaoUtilDataValorTest {

    private static final String CAMPO_DATA = "Data de abertura";

    private static final String CAMPO_VALOR = "Capital social";

    @Test
    public void deve_aceitar_data_de_hoje() {
        LocalDate hoje = LocalDate.now();
        assertThat(ValidacaoPreenchimentoCamposUtil.validarDataNaoFutura(hoje, CAMPO_DATA), is(hoje));
    }

    @Test
    public void deve_aceitar_data_passada() {
        LocalDate passada = LocalDate.of(2020, 1, 15);
        assertThat(ValidacaoPreenchimentoCamposUtil.validarDataNaoFutura(passada, CAMPO_DATA), is(passada));
    }

    @Test
    public void nao_deve_aceitar_data_futura() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarDataNaoFutura(LocalDate.now().plusDays(1), CAMPO_DATA));
        assertThat(excecao.getMessage(), is("O campo 'Data de abertura' não pode ser uma data futura"));
    }

    @Test
    public void nao_deve_aceitar_data_nula() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarDataNaoFutura(null, CAMPO_DATA));
        assertThat(excecao.getMessage(), is("O campo 'Data de abertura' é de preenchimento obrigatório"));
    }

    @Test
    public void deve_aceitar_valor_maior_que_zero() {
        BigDecimal valor = new BigDecimal("1000.50");
        assertThat(ValidacaoPreenchimentoCamposUtil.validarValorMaiorQueZero(valor, CAMPO_VALOR), is(valor));
    }

    @Test
    public void nao_deve_aceitar_valor_zero() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarValorMaiorQueZero(BigDecimal.ZERO, CAMPO_VALOR));
        assertThat(excecao.getMessage(), is("O campo 'Capital social' deve ser um valor maior que zero"));
    }

    @Test
    public void nao_deve_aceitar_valor_negativo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarValorMaiorQueZero(new BigDecimal("-1"), CAMPO_VALOR));
        assertThat(excecao.getMessage(), is("O campo 'Capital social' deve ser um valor maior que zero"));
    }

    @Test
    public void nao_deve_aceitar_valor_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarValorMaiorQueZero(null, CAMPO_VALOR));
        assertThat(excecao.getMessage(), is("O campo 'Capital social' é de preenchimento obrigatório"));
    }
}
