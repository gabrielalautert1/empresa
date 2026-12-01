
package br.com.contmatic.empresa.model.util;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.Test;

public class ValidacaoPreenchimentoCamposUtilTest {

    private static final String MSG_OBRIGATORIO_NUMERO = "O campo 'Numero' é de preenchimento obrigatório";

    private static final String MSG_NUMERO_INVALIDO = "O campo 'Numero' deve ser um número maior que zero";

    private static final String REGEX_CEP = "\\d{5}-?\\d{3}";

    @Test
    public void deve_aceitar_texto_preenchido() {
        assertThat(ValidacaoPreenchimentoCamposUtil.validarTextoObrigatorio("Contmatic", "Nome"), is("Contmatic"));
    }

    @Test
    public void nao_deve_aceitar_texto_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarTextoObrigatorio(null, "Nome"));
        assertThat(excecao.getMessage(), containsString("O campo 'Nome' é de preenchimento obrigatório"));
    }

    @Test
    public void nao_deve_aceitar_texto_so_com_espacos() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarTextoObrigatorio("   ", "Nome"));
        assertThat(excecao.getMessage(), containsString("O campo 'Nome' é de preenchimento obrigatório"));
    }

    @Test
    public void nao_deve_aceitar_nome_com_menos_de_3_caracteres() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarTamanho("Jo", "Nome", 3, 50));
        assertThat(excecao.getMessage(), containsString("O campo 'Nome' deve ter entre 3 e 50 caracteres"));
    }

    @Test
    public void deve_aceitar_nome_com_tamanho_dentro_do_limite() {
        assertThat(ValidacaoPreenchimentoCamposUtil.validarTamanho("Contmatic", "Nome", 3, 50), is("Contmatic"));
    }

    @Test
    public void nao_deve_aceitar_nome_com_mais_de_50_caracteres() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarTamanho("A".repeat(51), "Nome", 3, 50));
        assertThat(excecao.getMessage(), containsString("O campo 'Nome' deve ter entre 3 e 50 caracteres"));
    }

    @Test
    public void deve_aceitar_objeto_preenchido() {
        assertThat(ValidacaoPreenchimentoCamposUtil.validarObrigatorio(10, "Numero"), is(10));
    }

    @Test
    public void nao_deve_aceitar_objeto_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarObrigatorio(null, "Numero"));
        assertThat(excecao.getMessage(), containsString(MSG_OBRIGATORIO_NUMERO));
    }

    @Test
    public void deve_aceitar_numero_maior_que_zero() {
        assertThat(ValidacaoPreenchimentoCamposUtil.validarNumeroPositivo(1, "Numero"), is(1));
    }

    @Test
    public void nao_deve_aceitar_numero_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarNumeroPositivo(null, "Numero"));
        assertThat(excecao.getMessage(), containsString(MSG_OBRIGATORIO_NUMERO));
    }

    @Test
    public void nao_deve_aceitar_numero_zero() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarNumeroPositivo(0, "Numero"));
        assertThat(excecao.getMessage(), containsString(MSG_NUMERO_INVALIDO));
    }

    @Test
    public void nao_deve_aceitar_numero_negativo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarNumeroPositivo(-1, "Numero"));
        assertThat(excecao.getMessage(), containsString(MSG_NUMERO_INVALIDO));
    }

    @Test
    public void deve_aceitar_texto_no_formato_esperado() {
        assertThat(ValidacaoPreenchimentoCamposUtil.validarFormato("80010-000", REGEX_CEP, "CEP"), is("80010-000"));
    }

    @Test
    public void nao_deve_aceitar_texto_fora_do_formato_esperado() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarFormato("abc", REGEX_CEP, "CEP"));
        assertThat(excecao.getMessage(), containsString("O campo 'CEP' está inválido. Confira o que foi digitado"));
    }

    @Test
    public void nao_deve_aceitar_formato_com_texto_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarFormato(null, REGEX_CEP, "CEP"));
        assertThat(excecao.getMessage(), containsString("O campo 'CEP' é de preenchimento obrigatório"));
    }

    @Test
    public void deve_aceitar_data_de_hoje() {
        LocalDate hoje = LocalDate.now();
        assertThat(ValidacaoPreenchimentoCamposUtil.validarDataNaoFutura(hoje, "Data"), is(hoje));
    }

    @Test
    public void nao_deve_aceitar_data_futura() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarDataNaoFutura(LocalDate.now().plusDays(1), "Data"));
        assertThat(excecao.getMessage(), containsString("Data"));
    }

    @Test
    public void nao_deve_aceitar_data_nula() {
        assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarDataNaoFutura(null, "Data"));
    }

    @Test
    public void deve_aceitar_valor_maior_que_zero() {
        BigDecimal valor = new BigDecimal("10.00");
        assertThat(ValidacaoPreenchimentoCamposUtil.validarValorMaiorQueZero(valor, "Valor"), is(valor));
    }

    @Test
    public void nao_deve_aceitar_valor_zero() {
        assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarValorMaiorQueZero(BigDecimal.ZERO, "Valor"));
    }

    @Test
    public void nao_deve_aceitar_valor_negativo() {
        assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarValorMaiorQueZero(new BigDecimal("-1.00"), "Valor"));
    }

    @Test
    public void nao_deve_aceitar_valor_nulo() {
        assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarValorMaiorQueZero(null, "Valor"));
    }

    @Test
    public void deve_aceitar_numero_dentro_do_intervalo() {
        assertThat(ValidacaoPreenchimentoCamposUtil.validarNumeroEntre(5, 1, 10, "Numero", "Número inválido"), is(5));
    }

    @Test
    public void nao_deve_aceitar_numero_menor_que_minimo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarNumeroEntre(0, 1, 10, "Numero", "Número inválido"));
        assertThat(excecao.getMessage(), containsString("Número inválido"));
    }

    @Test
    public void nao_deve_aceitar_numero_maior_que_maximo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarNumeroEntre(11, 1, 10, "Numero", "Número inválido"));
        assertThat(excecao.getMessage(), containsString("Número inválido"));
    }

    @Test
    public void nao_deve_aceitar_numero_entre_nulo() {
        assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarNumeroEntre(null, 1, 10, "Numero", "Número inválido"));
    }

    @Test
    public void deve_aceitar_formato_com_mensagem_personalizada() {
        assertThat(ValidacaoPreenchimentoCamposUtil.validarFormato("12345", "\\d{5}", "CEP", "CEP inválido"), is("12345"));
    }

    @Test
    public void nao_deve_aceitar_formato_invalido_com_mensagem_personalizada() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarFormato("abc", "\\d{5}", "CEP", "CEP inválido"));
        assertThat(excecao.getMessage(), containsString("CEP inválido"));
    }

    @Test
    public void nao_deve_aceitar_formato_personalizado_nulo() {
        assertThrows(IllegalArgumentException.class, () -> ValidacaoPreenchimentoCamposUtil.validarFormato(null, "\\d{5}", "CEP", "CEP inválido"));
    }
}
