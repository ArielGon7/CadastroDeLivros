package com.devari.CadastroDeLivros.controller;

import com.devari.CadastroDeLivros.domain.Livro;
import com.devari.CadastroDeLivros.service.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService livroService;

    @GetMapping
    public List<Livro> findAll(){
        return livroService.findall();
    }

    @PostMapping
    public Livro save(@RequestBody Livro livro){
        return livroService.save(livro);
    }

    @DeleteMapping("/{id}")
    public void  delete(@PathVariable Long id){
         livroService.delete(id);
    }

    @PutMapping("/{id}")
    public Livro replace(@PathVariable Long id, @RequestBody Livro livro){
        return livroService.replace(id, livro);
    }



}
