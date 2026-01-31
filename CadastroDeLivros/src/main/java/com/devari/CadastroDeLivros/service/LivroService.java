package com.devari.CadastroDeLivros.service;

import com.devari.CadastroDeLivros.domain.Livro;
import com.devari.CadastroDeLivros.repository.LivroRepository;

import java.util.List;

public class LivroService {

    private LivroRepository livroRepository;

    public List<Livro> findALl() {
        return livroRepository.findAll();
    }
}
