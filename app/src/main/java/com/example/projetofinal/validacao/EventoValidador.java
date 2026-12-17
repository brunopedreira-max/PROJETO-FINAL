package com.example.projetofinal.validacao;

import java.util.Arrays;
import java.util.List;

public class EventoValidador {

    public static final int LIMITE_NOME_EVENTO = 100;
    public static final int LIMITE_LOCAL_EVENTO = 150;
    public static final int LIMITE_NOME_INGREDIENTE = 100;
    public static final List<String> UNIDADES = Arrays.asList("kg", "g", "L", "mL", "un");

    public void validarDadosEvento(String nome, String local, String data)
            throws ValidacaoException {
        if (vazio(nome) || vazio(local) || vazio(data)) {
            throw new ValidacaoException("Preencha nome, local e data");
        }
        if (nome.trim().length() > LIMITE_NOME_EVENTO) {
            throw new ValidacaoException("O nome do evento pode ter até "
                    + LIMITE_NOME_EVENTO + " caracteres");
        }
        if (local.trim().length() > LIMITE_LOCAL_EVENTO) {
            throw new ValidacaoException("O local pode ter até "
                    + LIMITE_LOCAL_EVENTO + " caracteres");
        }
    }

    public double validarOrcamento(String texto) throws ValidacaoException {
        if (vazio(texto)) {
            throw new ValidacaoException("Informe o orçamento");
        }
        Double valor = lerNumero(texto);
        if (valor == null || valor < 0) {
            throw new ValidacaoException("Orçamento inválido");
        }
        return valor;
    }

    public String validarNomeIngrediente(String nome) throws ValidacaoException {
        if (vazio(nome)) {
            throw new ValidacaoException("Informe o nome do ingrediente");
        }
        if (nome.trim().length() > LIMITE_NOME_INGREDIENTE) {
            throw new ValidacaoException("O nome do ingrediente pode ter até "
                    + LIMITE_NOME_INGREDIENTE + " caracteres");
        }
        return nome.trim();
    }

    public double validarQuantidade(String texto) throws ValidacaoException {
        Double valor = vazio(texto) ? null : lerNumero(texto);
        if (valor == null || valor <= 0) {
            throw new ValidacaoException("A quantidade deve ser maior que zero");
        }
        return valor;
    }

    public double validarCusto(String texto) throws ValidacaoException {
        if (vazio(texto)) {
            return 0;
        }
        Double valor = lerNumero(texto);
        if (valor == null || valor < 0) {
            throw new ValidacaoException("O custo é inválido");
        }
        return valor;
    }

    public void validarUnidade(String unidade) throws ValidacaoException {
        if (unidade == null || !UNIDADES.contains(unidade)) {
            throw new ValidacaoException("Escolha uma unidade de medida válida");
        }
    }

    public void validarNaoDuplicado(String nome, List<String> nomesExistentes)
            throws ValidacaoException {
        for (String existente : nomesExistentes) {
            if (existente.equalsIgnoreCase(nome)) {
                throw new ValidacaoException("\"" + nome + "\" já está na lista");
            }
        }
    }

    public void validarListaIngredientes(int total) throws ValidacaoException {
        if (total < 1) {
            throw new ValidacaoException("Adicione pelo menos um ingrediente à lista");
        }
    }

    public void validarUnidadeCompativel(String nome, String unidadeCadastrada,
                                         String unidadeEscolhida) throws ValidacaoException {
        if (!unidadeCadastrada.equals(unidadeEscolhida)) {
            throw new ValidacaoException("\"" + nome + "\" já existe em "
                    + unidadeCadastrada + ". Use a mesma unidade");
        }
    }

    private boolean vazio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    private Double lerNumero(String texto) {
        try {
            double valor = Double.parseDouble(texto.trim().replace(',', '.'));
            if (Double.isNaN(valor) || Double.isInfinite(valor)) {
                return null;
            }
            return valor;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
