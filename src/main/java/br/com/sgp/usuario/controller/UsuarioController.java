package br.com.sgp.usuario.controller;

import br.com.sgp.usuario.model.Usuario;
import br.com.sgp.usuario.repository.UsuarioRepository;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    // Rota GET: listar todos os Usuarios
    @GetMapping
    public List<Usuario> getAllUsuarios(){
        return usuarioRepository.findAll();
    }

    // Rota GET: buscar usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario>getUsuarioById(@PathVariable Long id){
        return usuarioRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Rota POST: Criar um novo usuario
    @PostMapping
    public Usuario createUsuario(@RequestBody Usuario usuario){
        return usuarioRepository.save(usuario);

    }

    // Rota PUT: Atualizar um produto existente 
    @PutMapping("/{id}")
    public ResponseEntity<Usuario>updateUsuario(@PathVariable Long id,
    @RequestBody Usuario usuarioDetails){
        return usuarioRepository.findById(id)
                .map(usuario -> {
                    
                     usuario.setNome(usuarioDetails.getNome());
                    usuario.setEmail(usuarioDetails.getEmail());
                    usuario.setSenha(usuarioDetails.getSenha());
                    usuario.setDataNascimento(usuarioDetails.getDataNascimento());
                    usuario.setStatus(usuarioDetails.getStatus());

                    Usuario updatedUsuario = usuarioRepository.save(usuario);

                    return ResponseEntity.ok(updatedUsuario);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Rota DELETE:deleta um usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id){
        return usuarioRepository.findById(id)
        .map(usuario -> {
            usuarioRepository.delete(usuario);
            return ResponseEntity.ok().<Void>build();
        })
        .orElse(ResponseEntity.notFound().build());
    }
}
