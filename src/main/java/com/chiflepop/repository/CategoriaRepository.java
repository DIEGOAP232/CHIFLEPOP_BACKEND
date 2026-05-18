package com.chiflepop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chiflepop.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

}
