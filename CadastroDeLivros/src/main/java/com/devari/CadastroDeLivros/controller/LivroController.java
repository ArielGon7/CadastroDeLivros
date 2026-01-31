package com.devari.CadastroDeLivros.controller;

import com.devari.CadastroDeLivros.domain.Livro;
import com.devari.CadastroDeLivros.service.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService livroService;

    @GetMapping
    public List<Livro> findAll(){
        return livroService.findALl();
    }

    @PostMapping
    public Livro save(@RequestBody Livro livro){
        return livroService.save(livro);
    }

    @DeleteMapping
    public void  delete(Long id){
         livroService.delete(id);
    }

    @PutMapping
    public Livro replace(Long id, Livro livro){
        return livroService.replace(id, livro);
    }



}
