package br.com.sgp.usuario.repository;

import br.com.sgp.usuario.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    
}
