package com.inndata021.ejercicio1.controller;

import com.inndata021.ejercicio1.dto.PersonaRequest;
import com.inndata021.ejercicio1.dto.PersonaResponse;
import com.inndata021.ejercicio1.entity.Persona;
import com.inndata021.ejercicio1.service.implementacion.PersonaService;
import feign.Param;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class PersonaController {
    @Autowired
    PersonaService personaService;
    @GetMapping("/personas")
    public List<PersonaResponse> readAll(){
        return personaService.readAll();
    }

    @PostMapping("/personas")
    public PersonaResponse create(@RequestBody PersonaRequest persona){
        return personaService.create(persona);
    }

    @GetMapping("/personaId")
    public List<Persona> findByIdIs(@PathParam("id") Integer id){
        return personaService.findByIdIs(id);
    }


    /*@GetMapping("/personas")
    public List<Persona> readAll() {
        return personaService.readAll();
    }

    @GetMapping("/personas/{id}")
    public Persona readByID(@PathVariable Integer id) {
        return personaService.readById(id);
    }

    @PostMapping("/personas")
    public Persona create(@RequestBody Persona persona) {
        return personaService.create(persona);
    }

    @PutMapping("/personas")
    public Persona updateById(@Param("id")Integer id, @RequestBody Persona persona) {
        return personaService.updateById(id, persona);
    }*/
}
