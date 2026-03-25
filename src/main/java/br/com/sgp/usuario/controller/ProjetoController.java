package br.com.sgp.usuario.controller;

import br.com.sgp.usuario.model.Projeto;
import br.com.sgp.usuario.repository.ProjetoRepository;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projeto")
public class ProjetoController {

    @Autowired
    private ProjetoRepository projetoRepository;

    // Rota GET:listar todos os Projetos
    @GetMapping
    public List<Projeto>getAllProjetos(){
        return projetoRepository.findAll();
    }

    // Rota GET: buscar projeto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Projeto>getProjetoById(@PathVariable Long id){
        return projetoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Rota POST: Criar um novo Projeto
    @PostMapping
    public Projeto createProjeto(@RequestBody Projeto projeto){
        return projetoRepository.save(projeto);

    }

    // Rota PUT: Atualizar um produto existente 
    @PutMapping("/{id}")
    public ResponseEntity<Projeto>updateProjeto(@PathVariable Long id,
    @RequestBody Projeto projetoDetails){
        return projetoRepository.findById(id)
                .map(projeto -> {
                    
                    projeto.setNome(projetoDetails.getNome());
                    projeto.setDescricao(projetoDetails.getDescricao());
                    projeto.setDataInicio(projetoDetails.getDataInicio());
                    projeto.setDataConclusao(projetoDetails.getDataConclusao());
                    projeto.setResponsavel(projetoDetails.getResponsavel());
                    projeto.setStatus(projetoDetails.getStatus());

                    Projeto updatedProjeto = projetoRepository.save(projeto);

                    return ResponseEntity.ok(updatedProjeto);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Rota DELETE:deleta um projeto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjeto(@PathVariable Long id){
        return projetoRepository.findById(id)
        .map(projeto -> {
            projetoRepository.delete(projeto);
            return ResponseEntity.ok().<Void>build();
        })
        .orElse(ResponseEntity.notFound().build());
    }


    
}