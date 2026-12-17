package com.example.projetofinal;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.example.projetofinal.validacao.EventoValidador;
import com.example.projetofinal.validacao.ValidacaoException;

import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class EventoValidadorTest {

    private static final double DELTA = 0.0001;
    private EventoValidador validador;

    @Before
    public void setUp() {
        validador = new EventoValidador();
    }

    // ==================== validarDadosEvento ====================

    @Test
    public void validarDadosEvento_dadosValidos_naoLancaExcecao() throws ValidacaoException {
        validador.validarDadosEvento("Casamento Silva", "Salão Central", "2026-12-20");
    }

    @Test
    public void validarDadosEvento_nosLimitesExatos_naoLancaExcecao() throws ValidacaoException {
        String nome100 = "  " + repetir('a', 100) + "  ";
        String local150 = "  " + repetir('b', 150) + "  ";

        validador.validarDadosEvento(nome100, local150, "2026-12-20");
    }

    @Test
    public void validarDadosEvento_camposVaziosOuNulos_lancaExcecao() {
        ValidacaoException e1 = assertThrows(ValidacaoException.class,
                () -> validador.validarDadosEvento("", "Salão", "2026-12-20"));
        assertEquals("Preencha nome, local e data", e1.getMessage());

        ValidacaoException e2 = assertThrows(ValidacaoException.class,
                () -> validador.validarDadosEvento("Festa", "   ", "2026-12-20"));
        assertEquals("Preencha nome, local e data", e2.getMessage());

        ValidacaoException e3 = assertThrows(ValidacaoException.class,
                () -> validador.validarDadosEvento("Festa", "Salão", null));
        assertEquals("Preencha nome, local e data", e3.getMessage());
    }

    @Test
    public void validarDadosEvento_nomeAcimaDoLimite_lancaExcecao() {
        String nome101 = repetir('a', 101);

        ValidacaoException e = assertThrows(ValidacaoException.class,
                () -> validador.validarDadosEvento(nome101, "Salão Central", "2026-12-20"));
        assertEquals("O nome do evento pode ter até 100 caracteres", e.getMessage());
    }

    @Test
    public void validarDadosEvento_localAcimaDoLimite_lancaExcecao() {
        String local151 = repetir('b', 151);

        ValidacaoException e = assertThrows(ValidacaoException.class,
                () -> validador.validarDadosEvento("Casamento", local151, "2026-12-20"));
        assertEquals("O local pode ter até 150 caracteres", e.getMessage());
    }

    // ==================== validarOrcamento ====================

    @Test
    public void validarOrcamento_valoresValidos_retornaDouble() throws ValidacaoException {
        assertEquals(0.0, validador.validarOrcamento("0"), DELTA);
        assertEquals(3200.50, validador.validarOrcamento("3200,50"), DELTA);
        assertEquals(3200.50, validador.validarOrcamento(" 3200.50 "), DELTA);
    }

    @Test
    public void validarOrcamento_vazioOuNulo_lancaExcecao() {
        ValidacaoException e1 = assertThrows(ValidacaoException.class,
                () -> validador.validarOrcamento(""));
        assertEquals("Informe o orçamento", e1.getMessage());

        ValidacaoException e2 = assertThrows(ValidacaoException.class,
                () -> validador.validarOrcamento(null));
        assertEquals("Informe o orçamento", e2.getMessage());
    }

    @Test
    public void validarOrcamento_invalidoOuNegativo_lancaExcecao() {
        String[] invalidos = {"-1", "-0.01", "abc", "NaN", "Infinity"};

        for (String valor : invalidos) {
            ValidacaoException e = assertThrows(ValidacaoException.class,
                    () -> validador.validarOrcamento(valor));
            assertEquals("Orçamento inválido", e.getMessage());
        }
    }

    // ==================== validarNomeIngrediente ====================

    @Test
    public void validarNomeIngrediente_valido_retornaSemEspacosExtras() throws ValidacaoException {
        assertEquals("Farinha de trigo", validador.validarNomeIngrediente("  Farinha de trigo  "));
        String nome100 = repetir('f', 100);
        assertEquals(nome100, validador.validarNomeIngrediente(nome100));
    }

    @Test
    public void validarNomeIngrediente_vazioOuNulo_lancaExcecao() {
        ValidacaoException e1 = assertThrows(ValidacaoException.class,
                () -> validador.validarNomeIngrediente("   "));
        assertEquals("Informe o nome do ingrediente", e1.getMessage());

        ValidacaoException e2 = assertThrows(ValidacaoException.class,
                () -> validador.validarNomeIngrediente(null));
        assertEquals("Informe o nome do ingrediente", e2.getMessage());
    }

    @Test
    public void validarNomeIngrediente_acimaDoLimite_lancaExcecao() {
        String nome101 = repetir('f', 101);

        ValidacaoException e = assertThrows(ValidacaoException.class,
                () -> validador.validarNomeIngrediente(nome101));
        assertEquals("O nome do ingrediente pode ter até 100 caracteres", e.getMessage());
    }

    // ==================== validarQuantidade ====================

    @Test
    public void validarQuantidade_valoresValidos_retornaDouble() throws ValidacaoException {
        assertEquals(2.0, validador.validarQuantidade("2"), DELTA);
        assertEquals(1.75, validador.validarQuantidade("1,75"), DELTA);
        assertEquals(0.5, validador.validarQuantidade(" 0.5 "), DELTA);
    }

    @Test
    public void validarQuantidade_zeroNegativoOuInvalido_lancaExcecao() {
        String[] invalidos = {null, "", "   ", "0", "-3", "texto", "NaN", "Infinity"};

        for (String valor : invalidos) {
            ValidacaoException e = assertThrows(ValidacaoException.class,
                    () -> validador.validarQuantidade(valor));
            assertEquals("A quantidade deve ser maior que zero", e.getMessage());
        }
    }

    // ==================== validarCusto ====================

    @Test
    public void validarCusto_vazioOuNulo_retornaZero() throws ValidacaoException {
        assertEquals(0.0, validador.validarCusto(null), DELTA);
        assertEquals(0.0, validador.validarCusto(""), DELTA);
        assertEquals(0.0, validador.validarCusto("   "), DELTA);
    }

    @Test
    public void validarCusto_valoresValidos_retornaDouble() throws ValidacaoException {
        assertEquals(0.0, validador.validarCusto("0"), DELTA);
        assertEquals(14.90, validador.validarCusto("14,90"), DELTA);
        assertEquals(14.90, validador.validarCusto("14.90"), DELTA);
    }

    @Test
    public void validarCusto_negativoOuInvalido_lancaExcecao() {
        String[] invalidos = {"-5", "abc", "NaN", "Infinity"};

        for (String valor : invalidos) {
            ValidacaoException e = assertThrows(ValidacaoException.class,
                    () -> validador.validarCusto(valor));
            assertEquals("O custo é inválido", e.getMessage());
        }
    }

    // ==================== validarUnidade ====================

    @Test
    public void validarUnidade_todasUnidadesPermitidas_naoLancaExcecao() throws ValidacaoException {
        for (String unidade : Arrays.asList("kg", "g", "L", "mL", "un")) {
            validador.validarUnidade(unidade);
        }
    }

    @Test
    public void validarUnidade_invalidaOuCaseDiferente_lancaExcecao() {
        String[] invalidas = {null, "", "KG", "ml", "litro"};

        for (String unidade : invalidas) {
            ValidacaoException e = assertThrows(ValidacaoException.class,
                    () -> validador.validarUnidade(unidade));
            assertEquals("Escolha uma unidade de medida válida", e.getMessage());
        }
    }

    // ==================== validarNaoDuplicado ====================

    @Test
    public void validarNaoDuplicado_nomeNovoOuListaVazia_naoLancaExcecao() throws ValidacaoException {
        validador.validarNaoDuplicado("Açúcar", Collections.emptyList());
        validador.validarNaoDuplicado("Açúcar", Arrays.asList("Farinha", "Leite"));
    }

    @Test
    public void validarNaoDuplicado_nomeDuplicadoIgnorandoCase_lancaExcecao() {
        List<String> existentes = Arrays.asList("Farinha", "Leite");

        ValidacaoException e = assertThrows(ValidacaoException.class,
                () -> validador.validarNaoDuplicado("farinha", existentes));
        assertEquals("\"farinha\" já está na lista", e.getMessage());
    }

    // ==================== validarListaIngredientes ====================

    @Test
    public void validarListaIngredientes_peloMenosUm_naoLancaExcecao() throws ValidacaoException {
        validador.validarListaIngredientes(1);
        validador.validarListaIngredientes(10);
    }

    @Test
    public void validarListaIngredientes_zeroOuNegativo_lancaExcecao() {
        ValidacaoException e1 = assertThrows(ValidacaoException.class,
                () -> validador.validarListaIngredientes(0));
        assertEquals("Adicione pelo menos um ingrediente à lista", e1.getMessage());

        ValidacaoException e2 = assertThrows(ValidacaoException.class,
                () -> validador.validarListaIngredientes(-1));
        assertEquals("Adicione pelo menos um ingrediente à lista", e2.getMessage());
    }

    // ==================== validarUnidadeCompativel ====================

    @Test
    public void validarUnidadeCompativel_unidadesIguais_naoLancaExcecao() throws ValidacaoException {
        validador.validarUnidadeCompativel("Farinha", "kg", "kg");
    }

    @Test
    public void validarUnidadeCompativel_unidadesDiferentes_lancaExcecao() {
        ValidacaoException e = assertThrows(ValidacaoException.class,
                () -> validador.validarUnidadeCompativel("Farinha", "kg", "g"));
        assertEquals("\"Farinha\" já existe em kg. Use a mesma unidade", e.getMessage());
    }

    // ==================== Auxiliar ====================

    private String repetir(char c, int quantidade) {
        StringBuilder sb = new StringBuilder(quantidade);
        for (int i = 0; i < quantidade; i++) {
            sb.append(c);
        }
        return sb.toString();
    }
}