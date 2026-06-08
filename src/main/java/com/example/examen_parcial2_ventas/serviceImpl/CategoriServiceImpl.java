package com.example.examen_parcial2_ventas.serviceImpl;

import com.example.examen_parcial2_ventas.model.Categoria;
import com.example.examen_parcial2_ventas.repository.CategoriaRepository;
import com.example.examen_parcial2_ventas.service.CategoriaService;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class CategoriServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public Categoria create(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    @Override
    public Categoria update(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    @Override
    public Optional<Categoria> read(Long aLong) {
        return categoriaRepository.findById(aLong);
    }

    @Override
    public void delete(Long aLong) {
        categoriaRepository.deleteById(aLong);
    }

    @Override
    public Iterable<Categoria> readAll() {
        return categoriaRepository.findAll();
    }
}
