package br.com.sgp.usuario.repository;

import br.com.sgp.usuario.model.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
    
}
