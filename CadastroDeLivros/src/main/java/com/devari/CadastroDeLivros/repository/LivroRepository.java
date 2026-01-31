package com.devari.CadastroDeLivros.repository;

import com.devari.CadastroDeLivros.domain.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {

}
