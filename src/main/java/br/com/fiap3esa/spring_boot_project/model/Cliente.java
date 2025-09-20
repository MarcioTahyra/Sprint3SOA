package br.com.fiap3esa.spring_boot_project.model;

import br.com.fiap3esa.spring_boot_project.model.enums.ObjetivoInvestimento;
import br.com.fiap3esa.spring_boot_project.model.enums.PerfilInvestidor;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cliente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome não pode ser vazio ou nulo.")
    private String nome;

    @Min(value = 18, message = "A idade mínima é 18 anos.")
    private int idade;

    private double liquidezDisponivel;

    @NotNull(message = "O perfil do investidor não pode ser nulo.")
    @Enumerated(EnumType.STRING)
    private PerfilInvestidor perfil;

    @NotNull(message = "O objetivo do investimento não pode ser nulo.")
    @Enumerated(EnumType.STRING)
    private ObjetivoInvestimento objetivo;
}