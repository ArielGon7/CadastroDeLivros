package com.devari.CadastroDeLivros.service;

import com.devari.CadastroDeLivros.domain.Livro;
import com.devari.CadastroDeLivros.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public List<Livro> findall() {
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
