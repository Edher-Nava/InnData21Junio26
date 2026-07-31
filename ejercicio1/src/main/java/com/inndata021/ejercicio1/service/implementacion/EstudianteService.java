package com.inndata021.ejercicio1.service.implementacion;

import com.inndata021.ejercicio1.entity.Estudiante;
import com.inndata021.ejercicio1.repository.EstudianteRepository;
import com.inndata021.ejercicio1.service.IEstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService implements IEstudianteService {

    @Autowired
    EstudianteRepository estudianteRepository;

    @Override
    public List<Estudiante> readAll() {
        return List.of();
    }

    @Override
    public Estudiante readById(Integer id) {
        return null;
    }

    @Override
    public Estudiante create(Estudiante estudiante) {
        return null;
    }

    @Override
    public Estudiante updateById(Integer id, Estudiante estudiante) {
        return null;
    }
}
