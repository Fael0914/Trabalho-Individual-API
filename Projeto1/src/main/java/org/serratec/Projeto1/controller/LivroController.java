package org.serratec.Projeto1.controller;

import jakarta.validation.Valid;
import org.serratec.Projeto1.domain.Livro;
import org.serratec.Projeto1.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;

    @GetMapping
    public ResponseEntity<List<Livro>> buscarTodos() {
        List<Livro> livros = livroRepository.findAll();
        return ResponseEntity.ok().body(livros);
    }

    @GetMapping("{id}")
    public ResponseEntity<Livro> buscarPorId(@PathVariable Long id) {
        Optional <Livro> livro = livroRepository.findById(id);
        if (livro.isPresent()) {
            return ResponseEntity.ok().body(livro.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Livro> inserir(@Valid @RequestBody Livro livro) {
        livroRepository.save(livro);
        return ResponseEntity.ok().body(livro);
    }

    @PutMapping("{id}")
    public ResponseEntity<Livro> atualizar(@PathVariable Long id, @Valid @RequestBody Livro livro) {
        livro.setId(id);
        livroRepository.save(livro);
        return ResponseEntity.ok().body(livro);
    }

    @DeleteMapping("{id}")
    public void remover(@PathVariable Long id) {
        livroRepository.deleteById(id);
    }

}
