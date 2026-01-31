package com.devari.CadastroDeLivros.service;

import com.devari.CadastroDeLivros.domain.Livro;
import com.devari.CadastroDeLivros.repository.LivroRepository;

import java.util.List;

public class LivroService {

    private LivroRepository livroRepository;

    public List<Livro> findALl() {
        return livroRepository.findAll();
    }

    public Livro save(Livro livro) {
        return livroRepository.save(livro);
    }

    public void delete(Long id) {
        livroRepository.deleteById(id);
    }

    public Livro replace(Long id, Livro livro){
        Livro livrodb = livroRepository.findById(id).orElseThrow(() -> new RuntimeException("Livro not found"));
        livrodb.setName(livro.getName());
        return livroRepository.save(livrodb);
    }
}
