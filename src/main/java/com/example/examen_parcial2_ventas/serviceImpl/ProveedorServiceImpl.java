package com.example.examen_parcial2_ventas.serviceImpl;

import com.example.examen_parcial2_ventas.model.Proveedor;
import com.example.examen_parcial2_ventas.repository.ProveedorRepository;
import com.example.examen_parcial2_ventas.service.CategoriaService;
import com.example.examen_parcial2_ventas.service.ProveedorSercice;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class ProveedorServiceImpl implements ProveedorSercice {

    private final ProveedorRepository proveedorRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public Proveedor create(Proveedor proveedor) {
        return proveedorRepository.save(proveedor);
    }

    @Override
    public Proveedor update(Proveedor proveedor) {
        return proveedorRepository.save(proveedor);
    }

    @Override
    public Optional<Proveedor> read(Long aLong) {
        return proveedorRepository.findById(aLong);
    }

    @Override
    public void delete(Long aLong) {
        proveedorRepository.deleteById(aLong);
    }

    @Override
    public Iterable<Proveedor> readAll() {
        return proveedorRepository.findAll();
    }
}
