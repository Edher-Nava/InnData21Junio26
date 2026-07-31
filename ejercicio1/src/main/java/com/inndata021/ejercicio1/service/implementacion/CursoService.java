package com.inndata021.ejercicio1.service.implementacion;

import com.inndata021.ejercicio1.entity.Curso;
import com.inndata021.ejercicio1.repository.CursoRepository;
import com.inndata021.ejercicio1.service.ICursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService implements ICursoService {

    @Autowired
    CursoRepository cursoRepository;

    @Override
    public List<Curso> readAll() {
        return List.of();
    }

    @Override
    public Curso readById(Integer id) {
        return null;
    }

    @Override
    public Curso create(Curso curso) {
        return null;
    }

    @Override
    public Curso updateById(Integer id, Curso curso) {
        return null;
    }
}
