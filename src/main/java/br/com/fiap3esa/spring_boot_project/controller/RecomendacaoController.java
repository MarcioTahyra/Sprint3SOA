package br.com.fiap3esa.spring_boot_project.controller;

import br.com.fiap3esa.spring_boot_project.dto.RecomendacaoRequestDTO;
import br.com.fiap3esa.spring_boot_project.dto.RecomendacaoResponseDTO;
import br.com.fiap3esa.spring_boot_project.service.RecomendacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recomendacoes")
public class RecomendacaoController {

    private final RecomendacaoService recomendacaoService;

    public RecomendacaoController(RecomendacaoService recomendacaoService) {
        this.recomendacaoService = recomendacaoService;
    }

    @PostMapping
    public ResponseEntity<RecomendacaoResponseDTO> recomendar(@RequestBody RecomendacaoRequestDTO request) {
        RecomendacaoResponseDTO resposta = recomendacaoService.recomendarCarteira(request);
        return ResponseEntity.ok(resposta);
    }
}
