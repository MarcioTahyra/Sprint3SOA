package br.com.fiap3esa.spring_boot_project.repository;

import br.com.fiap3esa.spring_boot_project.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
