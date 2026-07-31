package com.inndata021.ejercicio1.repository;

import com.inndata021.ejercicio1.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepository extends JpaRepository<Estudiante, Integer> {
}
