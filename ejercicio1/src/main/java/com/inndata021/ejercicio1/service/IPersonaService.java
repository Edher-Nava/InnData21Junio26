package com.inndata021.ejercicio1.service;

import com.inndata021.ejercicio1.dto.PersonaRequest;
import com.inndata021.ejercicio1.dto.PersonaResponse;
import com.inndata021.ejercicio1.entity.Persona;

import java.util.List;

public interface IPersonaService {
    public List<PersonaResponse> readAll();
    public PersonaResponse create(PersonaRequest persona);
    public List<Persona> findByIdIs(Integer id);

    /*public List<Persona> readAll();
    public Persona readById(Integer id);
    public Persona create(Persona persona);
    public Persona updateById(Integer id, Persona persona);*/
    // Borrado físico/total
    //public String deleteById(Integer id);
    // Borrado lógico/parcial
    //public Boolean changeAvailability(Integer id);
}
