package br.com.sgp.usuario.controller;

import br.com.sgp.usuario.model.Tarefa;
import br.com.sgp.usuario.repository.TarefaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tarefa")
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

     // Rota GET:listar todas as Tarefa 
    @GetMapping
    public List<Tarefa>getAllTarefa(){
        return tarefaRepository.findAll();
    }

    // Rota GET: Buscar tarefa por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa>getTarefaByID(@PathVariable Long id){
        return tarefaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    // Rota Post:Criar uma tarefa
    @PostMapping
    public Tarefa createTarefa(@RequestBody Tarefa tarefa){
        return tarefaRepository.save(tarefa);
    }

    // Rota PUT: Atualizar uma Tarefa existente 
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa>updateTarefa(@PathVariable Long id,
    @RequestBody Tarefa tarefaDetails){
        return tarefaRepository.findById(id)
                .map(tarefa -> {
                    
                    tarefa.setTitulo(tarefaDetails.getTitulo());
                    tarefa.setDescricao(tarefaDetails.getDescricao());
                    tarefa.setDataCriacao(tarefaDetails.getDataCriacao());
                    tarefa.setDataConclusao(tarefaDetails.getDataConclusao());
                    tarefa.setPrioridade(tarefaDetails.getPrioridade());
                    tarefa.setStatus(tarefaDetails.getStatus());

                    Tarefa updatedTarefa = tarefaRepository.save(tarefa);

                    return ResponseEntity.ok(updatedTarefa);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Rota DELETE:deleta uma tarefa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTarefa(@PathVariable Long id){
        return tarefaRepository.findById(id)
        .map(tarefa -> {
            tarefaRepository.delete(tarefa);
            return ResponseEntity.ok().<Void>build();
        })
        .orElse(ResponseEntity.notFound().build());
    }



    
}
