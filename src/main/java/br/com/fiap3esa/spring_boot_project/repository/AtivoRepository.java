package br.com.fiap3esa.spring_boot_project.repository;

import br.com.fiap3esa.spring_boot_project.model.Ativo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AtivoRepository extends JpaRepository<Ativo, Long> {
}
