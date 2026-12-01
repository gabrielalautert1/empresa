
package br.com.contmatic.empresa.model;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.junit.Assert.assertThrows;

import java.time.LocalDateTime;

import org.junit.Before;
import org.junit.Test;

public class EnderecoTest {

    private static final String LOGRADOURO = "Rua das Flores";

    private static final Integer NUMERO = 100;

    private static final String CEP = "80010-000";

    private static final String CIDADE = "Curitiba";

    private static final LocalDateTime DATA_HORA_CRIACAO = LocalDateTime.of(2025, 1, 2, 3, 0);

    private static final String USUARIO_CRIACAO = "gabrielaLautert";

    private Endereco endereco;

    @Before
    public void criarEndereco() {
        endereco = new Endereco(LOGRADOURO, NUMERO, CEP, CIDADE, DATA_HORA_CRIACAO, USUARIO_CRIACAO);
    }

    @Test
    public void deve_criar_endereco_com_dados_validos() {
        assertThat(endereco.getLogradouro(), is(LOGRADOURO));
        assertThat(endereco.getNumero(), is(NUMERO));
        assertThat(endereco.getCep(), is(CEP));
        assertThat(endereco.getCidade(), is(CIDADE));
    }

    @Test
    public void nao_deve_aceitar_logradouro_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> endereco.setLogradouro(null));
        assertThat(excecao.getMessage(), is("O campo 'Logradouro' é de preenchimento obrigatório"));
    }

    @Test
    public void nao_deve_aceitar_logradouro_com_menos_de_3_caracteres() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> endereco.setLogradouro("AB"));
        assertThat(excecao.getMessage(), is("O campo 'Logradouro' deve ter entre 3 e 100 caracteres"));
    }

    @Test
    public void nao_deve_aceitar_logradouro_vazio() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> endereco.setLogradouro(""));
        assertThat(excecao.getMessage(), is("O campo 'Logradouro' é de preenchimento obrigatório"));
    }

    @Test
    public void nao_deve_aceitar_numero_nulo() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> endereco.setNumero(null));
        assertThat(excecao.getMessage(), is("O campo 'Número' é de preenchimento obrigatório"));
    }

    @Test
    public void nao_deve_aceitar_numero_zero() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> endereco.setNumero(0));
        assertThat(excecao.getMessage(), is("O campo 'Número' deve ser um número maior que zero"));
    }

    @Test
    public void nao_deve_aceitar_cep_fora_do_formato() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> endereco.setCep("123"));
        assertThat(excecao.getMessage(), is("O campo 'CEP' está inválido. Confira o que foi digitado"));
    }

    @Test
    public void nao_deve_aceitar_cep_vazio() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> endereco.setCep(""));
        assertThat(excecao.getMessage(), is("O campo 'CEP' é de preenchimento obrigatório"));
    }

    @Test
    public void nao_deve_aceitar_cidade_nula() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> endereco.setCidade(null));
        assertThat(excecao.getMessage(), is("O campo 'Cidade' é de preenchimento obrigatório"));
    }

    @Test
    public void nao_deve_aceitar_cidade_com_menos_de_2_caracteres() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> endereco.setCidade("A"));
        assertThat(excecao.getMessage(), is("O campo 'Cidade' deve ter entre 2 e 60 caracteres"));
    }

    @Test
    public void nao_deve_aceitar_cidade_vazia() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> endereco.setCidade(""));
        assertThat(excecao.getMessage(), is("O campo 'Cidade' é de preenchimento obrigatório"));
    }

    @Test
    public void deve_ser_igual_ao_mesmo_objeto() {
        Endereco mesmoEndereco = endereco;
        assertThat(endereco.equals(mesmoEndereco), is(true));
    }

    @Test
    public void deve_ser_igual_a_endereco_com_mesmo_cep_e_numero() {
        Endereco outroEndereco = new Endereco("Avenida Brasil", NUMERO, CEP, "Londrina", DATA_HORA_CRIACAO, USUARIO_CRIACAO);
        assertThat(endereco.equals(outroEndereco), is(true));
        assertThat(endereco.hashCode(), is(outroEndereco.hashCode()));
    }

    @Test
    public void nao_deve_ser_igual_a_nulo() {
        assertThat(endereco.equals(null), is(false));
    }

    @Test
    public void nao_deve_ser_igual_a_objeto_de_outro_tipo() {
        assertThat(endereco.equals(new Object()), is(false));
    }

    @Test
    public void nao_deve_ser_igual_a_endereco_com_cep_diferente() {
        Endereco outroEndereco = new Endereco(LOGRADOURO, NUMERO, "80010-001", CIDADE, DATA_HORA_CRIACAO, USUARIO_CRIACAO);
        assertThat(endereco.equals(outroEndereco), is(false));
    }

    @Test
    public void nao_deve_ser_igual_a_endereco_com_numero_diferente() {
        Endereco outroEndereco = new Endereco(LOGRADOURO, 101, CEP, CIDADE, DATA_HORA_CRIACAO, USUARIO_CRIACAO);
        assertThat(endereco.equals(outroEndereco), is(false));
    }

    @Test
    public void deve_gerar_hashcode_diferente_para_enderecos_diferentes() {
        Endereco outroEndereco = new Endereco(LOGRADOURO, 101, CEP, CIDADE, DATA_HORA_CRIACAO, USUARIO_CRIACAO);
        assertThat(endereco.hashCode(), is(not(outroEndereco.hashCode())));
    }

    @Test
    public void deve_apresentar_os_dados_no_to_string() {
        assertThat(endereco.toString(), is("Endereco [logradouro=Rua das Flores, numero=100, cep=80010-000, cidade=Curitiba]"));
    }
}
