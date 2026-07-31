package com.inndata021.ejercicio1.service.implementacion;

import com.inndata021.ejercicio1.entity.Profesor;
import com.inndata021.ejercicio1.repository.ProfesorRepository;
import com.inndata021.ejercicio1.service.IProfesorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorService implements IProfesorService {

    @Autowired
    ProfesorRepository profesorRepository;

    @Override
    public List<Profesor> readAll() {
        return profesorRepository.findAll();
    }

    @Override
    public Profesor readById(Integer id) {
        return profesorRepository.findById(id).orElse(null);
    }

    @Override
    public Profesor create(Profesor profesor) {
        return profesorRepository.save(profesor);
    }

    @Override
    public Profesor updateById(Integer id, Profesor profesor) {
        Optional<Profesor> profesorActualizar = profesorRepository.findById(id);
        if (profesorActualizar.isPresent()) {
            Profesor profesor2 = profesorActualizar.get();
            profesor2.setNombre(profesor.getNombre());
            profesor2.setEspecialidad(profesor.getEspecialidad());
            profesorRepository.save(profesor2);
        }
    }
}
