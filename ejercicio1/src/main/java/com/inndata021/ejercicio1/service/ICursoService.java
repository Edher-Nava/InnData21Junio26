package com.inndata021.ejercicio1.service;

import com.inndata021.ejercicio1.entity.Curso;

import java.util.List;

public interface ICursoService {
    public List<Curso> readAll();
    public Curso readById(Integer id);
    public Curso create(Curso curso);
    public Curso updateById(Integer id, Curso curso);
    // Borrado físico/total
    //public String deleteById(Integer id);
    // Borrado lógico/parcial
    //public Boolean changeAvailability(Integer id);
}
