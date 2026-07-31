package com.inndata021.ejercicio1.service.implementacion;

import com.inndata021.ejercicio1.dto.PersonaRequest;
import com.inndata021.ejercicio1.dto.PersonaResponse;
import com.inndata021.ejercicio1.entity.Departamento;
import com.inndata021.ejercicio1.entity.Persona;
import com.inndata021.ejercicio1.repository.DepartamentoRepository;
import com.inndata021.ejercicio1.repository.PersonaRepository;
import com.inndata021.ejercicio1.service.IPersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonaService implements IPersonaService {

    @Autowired
    PersonaRepository personaRepository;
    @Autowired
    DepartamentoRepository departamentoRepository;
    @Override
    public List<PersonaResponse> readAll() {
        return personaRepository.findAll().stream().map(persona->
                {
                    PersonaResponse personaResponse= new PersonaResponse();
                    personaResponse.setIdPersona(persona.getIdPersona());
                    personaResponse.setNombre(persona.getNombre());
                    personaResponse.setEdad(persona.getEdad());
                    personaResponse.setIdDepartamento(persona.getIdDepartamento().getId());
                    return personaResponse;
                }
        ).toList();

    }
    @Override
    public PersonaResponse create(PersonaRequest persona) {
        Persona personaACrear= new Persona();
        personaACrear.setNombre(persona.getNombre());
        personaACrear.setDireccion(persona.getDireccion());
        Departamento departamento=departamentoRepository.findById(persona.getIdDepartamento()).orElse(null);            personaACrear.setIdDepartamento(departamento);
        personaACrear.setEdad(0);
        //Guardar en el repositorio
        personaRepository.save(personaACrear);
        //Ahora se crea la respuesta
        PersonaResponse personaResponse= new PersonaResponse();
        personaResponse.setIdPersona(personaACrear.getIdPersona());
        personaResponse.setNombre(personaACrear.getNombre());
        //edad idDepartamento
        personaResponse.setEdad(personaACrear.getEdad());
        if(personaACrear.getIdDepartamento()!=null){
            personaResponse.setIdDepartamento(personaACrear.getIdDepartamento().getId());
        }
        return personaResponse;
    }
    @Override
    public List<Persona> findByIdIs(Integer id) {
        return personaRepository.findByIdPersonaIs(id);
    }


    /*@Override
    public List<Persona> readAll() {
        return personaRepository.findAll();
    }

    @Override
    public Persona readById(Integer id) {
        return personaRepository.findById(id).orElse(null);
    }

    @Override
    public Persona create(Persona persona) {
        return personaRepository.save(persona);
    }

    @Override
    public Persona updateById(Integer id, Persona persona) {
        Optional<Persona> personaActualizar = personaRepository.findById(id);
        if (personaActualizar.isPresent()) {
            Persona persona2 = personaActualizar.get();
            persona2.setNombre(persona.getNombre());
            persona2.setEdad(persona.getEdad());
            persona2.setDireccion(persona.getDireccion());
            persona2.setIdDepartamento(persona.getIdDepartamento());
            personaRepository.save(persona2);

            return persona2;
        } else {
            return new Persona();
        }
    }*/
}
