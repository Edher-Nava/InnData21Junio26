package com.inndata021.ejercicio1.repository;

import com.inndata021.ejercicio1.entity.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfesorRepository extends JpaRepository<Profesor, Integer> {
}
