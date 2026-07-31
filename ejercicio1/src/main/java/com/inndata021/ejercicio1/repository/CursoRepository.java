package com.inndata021.ejercicio1.repository;

import com.inndata021.ejercicio1.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Integer> {
}
