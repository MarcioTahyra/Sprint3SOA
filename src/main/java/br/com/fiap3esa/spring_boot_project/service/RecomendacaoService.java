package br.com.fiap3esa.spring_boot_project.service;

import br.com.fiap3esa.spring_boot_project.dto.RecomendacaoRequestDTO;
import br.com.fiap3esa.spring_boot_project.dto.RecomendacaoResponseDTO;
import br.com.fiap3esa.spring_boot_project.model.Ativo;
import br.com.fiap3esa.spring_boot_project.repository.AtivoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecomendacaoService {

    private final AtivoRepository ativoRepository;

    public RecomendacaoService(AtivoRepository ativoRepository) {
        this.ativoRepository = ativoRepository;
    }

    public RecomendacaoResponseDTO recomendarCarteira(RecomendacaoRequestDTO request) {
        List<Ativo> todosAtivos = ativoRepository.findAll();

        List<String> recomendados;
        String explicacao;

        switch (request.getPerfil()) {
            case CONSERVADOR:
                recomendados = todosAtivos.stream()
                        .filter(a -> "BAIXO".equalsIgnoreCase(a.getRisco()))
                        .map(Ativo::getNome)
                        .collect(Collectors.toList());
                explicacao = "Cliente conservador: priorizamos ativos de baixo risco e alta liquidez.";
                break;
            case MODERADO:
                recomendados = todosAtivos.stream()
                        .filter(a -> !"ALTO".equalsIgnoreCase(a.getRisco()))
                        .map(Ativo::getNome)
                        .collect(Collectors.toList());
                explicacao = "Cliente moderado: balanceamos renda fixa e variável.";
                break;
            case AGRESSIVO:
                recomendados = todosAtivos.stream()
                        .map(Ativo::getNome)
                        .collect(Collectors.toList());
                explicacao = "Cliente agressivo: maior exposição a renda variável e ativos de risco.";
                break;
            default:
                recomendados = todosAtivos.stream()
                        .map(Ativo::getNome)
                        .collect(Collectors.toList());
                explicacao = "Perfil não identificado, mostramos todos os ativos disponíveis.";
        }

        return new RecomendacaoResponseDTO(request.getNomeCliente(), recomendados, explicacao);
    }
}
