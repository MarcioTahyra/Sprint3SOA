package br.com.fiap3esa.spring_boot_project.dto;

import java.util.List;

public class RecomendacaoResponseDTO {
    private String nomeCliente;
    private List<String> nomesAtivos;
    private String explicacao;

    public RecomendacaoResponseDTO(String nomeCliente, List<String> nomesAtivos, String explicacao) {
        this.nomeCliente = nomeCliente;
        this.nomesAtivos = nomesAtivos;
        this.explicacao = explicacao;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public List<String> getNomesAtivos() {
        return nomesAtivos;
    }

    public void setNomesAtivos(List<String> nomesAtivos) {
        this.nomesAtivos = nomesAtivos;
    }

    public String getExplicacao() {
        return explicacao;
    }

    public void setExplicacao(String explicacao) {
        this.explicacao = explicacao;
    }
}
