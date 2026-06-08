package com.example.examen_parcial2_ventas.serviceImpl;

import com.example.examen_parcial2_ventas.model.Producto;
import com.example.examen_parcial2_ventas.repository.ProductoRepository;
import com.example.examen_parcial2_ventas.service.ProductoService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public Producto create(Producto producto) {
        if(producto.getId() == null){
            if(productoRepository.existsByNombreIgnoreCase(producto.getNombre())){
                throw new RuntimeException("Ya existe un producto con ese nombre");
            }
        }else{
            if(productoRepository.existsByNombreIgnoreCaseAndIdNot(producto.getNombre(), producto.getId())){
                throw new RuntimeException("Ya existe otro producto con ese nombre");
            }
        }
        return productoRepository.save(producto);
    }

    @Override
    public Producto update(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public Optional<Producto> read(Long aLong) {
        return productoRepository.findById(aLong);
    }

    @Override
    public void delete(Long aLong) {
        productoRepository.deleteById(aLong);
    }

    @Override
    public Iterable<Producto> readAll() {
        return productoRepository.findAll();
    }
}
