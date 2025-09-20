package br.com.fiap3esa.spring_boot_project.dto;

import br.com.fiap3esa.spring_boot_project.model.enums.PerfilInvestidor;
import br.com.fiap3esa.spring_boot_project.model.enums.ObjetivoInvestimento;
import lombok.Data;

@Data
public class RecomendacaoRequestDTO {
    private String nomeCliente;
    private int idade;
    private double liquidezDisponivel;

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getLiquidezDisponivel() {
        return liquidezDisponivel;
    }

    public void setLiquidezDisponivel(double liquidezDisponivel) {
        this.liquidezDisponivel = liquidezDisponivel;
    }

    public PerfilInvestidor getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilInvestidor perfil) {
        this.perfil = perfil;
    }

    public ObjetivoInvestimento getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(ObjetivoInvestimento objetivo) {
        this.objetivo = objetivo;
    }

    private PerfilInvestidor perfil;
    private ObjetivoInvestimento objetivo;
}
