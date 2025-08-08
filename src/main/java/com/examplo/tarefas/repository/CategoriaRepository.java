package com.examplo.tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examplo.tarefas.entity.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}
