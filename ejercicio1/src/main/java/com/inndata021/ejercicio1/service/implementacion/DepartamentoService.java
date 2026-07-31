package com.inndata021.ejercicio1.service.implementacion;

import com.inndata021.ejercicio1.dto.DepartamentoResponse;
import com.inndata021.ejercicio1.entity.Departamento;
import com.inndata021.ejercicio1.repository.DepartamentoRepository;
import com.inndata021.ejercicio1.service.IDepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService implements IDepartamentoService {

    @Autowired // Inyeccion de dependencias
    DepartamentoRepository departamentoRepository;
    @Override
    public List<Departamento> readAll() {
        return departamentoRepository.findAll().stream().filter(departamento -> departamento.getDisponibilidad()).toList();
    }

    @Override
    public Departamento readById(Integer id) {
        return departamentoRepository.findById(id).orElse(null);
    }

    @Override
    public Departamento create(Departamento departamento) {
        return departamentoRepository.save(departamento);
    }

    @Override
    public Departamento updateById(Integer id, Departamento departamento) {
        Optional<Departamento> departamentoAtualizar = departamentoRepository.findById(id);
        if (departamentoAtualizar.isPresent()) {
            Departamento departamento2 = departamentoAtualizar.get();
            departamento2.setM2(departamento.getM2());
            departamento2.setPrecio(departamento.getPrecio());
            departamentoRepository.save(departamento2);
            return departamento2;
        } else {
            return new Departamento();
        }
    }

    @Override
    public String deleteById(Integer id) {
        Optional<Departamento> departamentoABorrar = departamentoRepository.findById(id);
        if (departamentoABorrar.isPresent()) {
            Departamento departamento = departamentoABorrar.get();
            departamentoRepository.delete(departamento);
            return "Departamento Borrado";
        } else {
            return "Departamento no encontrado";
        }
    }

    @Override
    public Boolean changeAvailability(Integer id) {
        Optional<Departamento> departamentoEncontrar = departamentoRepository.findById(id);
        if (departamentoEncontrar.isPresent()) {
            Departamento departamentoDisponible = departamentoEncontrar.get();
            departamentoDisponible.setDisponibilidad(false);
            departamentoRepository.save(departamentoDisponible);
            return departamentoDisponible.getDisponibilidad();
        } else {
            return new Departamento().getDisponibilidad();
        }
    }

    @Override
    public List<DepartamentoResponse> departamentosBaratos(Double precio) {
        return departamentoRepository.findByPrecioLessThan(precio).stream().map(
                departamento -> {
                    // Instanciar a un DepartamentoResponse
                    DepartamentoResponse departamentoResponse = new DepartamentoResponse();
                    departamentoResponse.setId(departamento.getId());
                    departamentoResponse.setM2(departamento.getM2());
                    departamentoResponse.setPrecios(departamento.getPrecio());
                    return departamentoResponse;
                }
        ).toList();
    }

    @Override
    public List<DepartamentoResponse> precioAndM2(Double precio, Integer m2) {
        return departamentoRepository.findByPrecioLessThanAndM2GreaterThan(precio, m2).stream().map(
                departamento -> {
                    // Instanciar a un DepartamentoResponse
                    DepartamentoResponse departamentoResponse = new DepartamentoResponse();
                    departamentoResponse.setId(departamento.getId());
                    departamentoResponse.setM2(departamento.getM2());
                    departamentoResponse.setPrecios(departamento.getPrecio());
                    return departamentoResponse;
                }
        ).toList();
    }

    @Override
    public List<Departamento> precioActivo(Double precio, Boolean activo) {
        return departamentoRepository.precioActivo(precio, activo);
    }
}
