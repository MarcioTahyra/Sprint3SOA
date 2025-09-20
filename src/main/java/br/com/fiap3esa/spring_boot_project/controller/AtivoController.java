package br.com.fiap3esa.spring_boot_project.controller;

import br.com.fiap3esa.spring_boot_project.model.Ativo;
import br.com.fiap3esa.spring_boot_project.repository.AtivoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ativos")
public class AtivoController {

    private final AtivoRepository ativoRepository;

    public AtivoController(AtivoRepository ativoRepository) {
        this.ativoRepository = ativoRepository;
    }

    @GetMapping
    public List<Ativo> listar() {
        return ativoRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Ativo> salvar(@RequestBody Ativo ativo) {
        Ativo salvo = ativoRepository.save(ativo);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ativo> buscarPorId(@PathVariable Long id) {
        return ativoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (ativoRepository.existsById(id)) {
            ativoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
