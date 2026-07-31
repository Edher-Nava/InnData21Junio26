package com.inndata021.ejercicio1.controller;

import com.inndata021.ejercicio1.dto.DepartamentoResponse;
import com.inndata021.ejercicio1.entity.Departamento;
import com.inndata021.ejercicio1.service.implementacion.DepartamentoService;
import feign.Param;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")

public class DepartamentoController {
    @Autowired
    DepartamentoService departamentoService;
    /* Peticiones del protocolo REST:
    get para leer
    put para actualizar
    post para crear
    delete para borrar
     */
    @GetMapping("/departamentos")
    public List<Departamento> readAll() {
        return departamentoService.readAll();
    }

    @GetMapping("/departamentos/{id}")
    public Departamento readByID(@PathVariable Integer id) {
        return departamentoService.readById(id);
    }

    @PostMapping("/departamentos")
    public Departamento create(@RequestBody Departamento departamento) {
        return departamentoService.create(departamento);
    }

    @PutMapping("/departamentos")
    public Departamento updateById(@Param("id")Integer id, @RequestBody Departamento departamento) {
        return departamentoService.updateById(id, departamento);
    }

    @DeleteMapping("/departamentos")
    public String deleteById(@PathParam("id") Integer id) {
        return departamentoService.deleteById(id);
    }

    @DeleteMapping("/departamentos/{id}")
    public Boolean changeAvailability(@PathVariable Integer id) {
        return departamentoService.changeAvailability(id);
    }

    @GetMapping("/departamentosPrecio")
    public List<DepartamentoResponse> departamentosBaratos(@PathParam("precio") Double precio){
        return departamentoService.departamentosBaratos(precio);
    }

    @GetMapping("/precioAndM2")
    public List<DepartamentoResponse> precioAndM2(@PathParam("precio") Double precio, @PathParam("m2")Integer m2) {
        return departamentoService.precioAndM2(precio, m2);
    }

    @GetMapping("/precioActivo")
    public List<Departamento> precioActivo(@PathParam("precio") Double precio, @PathParam("activo") Boolean activo) {
        return departamentoService.precioActivo(precio, activo);
    }
}
