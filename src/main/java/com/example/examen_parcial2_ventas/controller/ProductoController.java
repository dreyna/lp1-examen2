package com.example.examen_parcial2_ventas.controller;

import com.example.examen_parcial2_ventas.model.Producto;
import com.example.examen_parcial2_ventas.service.CategoriaService;
import com.example.examen_parcial2_ventas.service.ProductoService;
import com.example.examen_parcial2_ventas.service.ProveedorSercice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;
    private final ProveedorSercice proveedorSercice;

    public ProductoController(ProductoService productoService, CategoriaService categoriaService, ProveedorSercice proveedorSercice) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
        this.proveedorSercice = proveedorSercice;
    }

    @GetMapping
    public String vistaProduto(Model model){
        model.addAttribute("categorias",categoriaService.readAll());
        model.addAttribute("proveedores",proveedorSercice.readAll());

        return "productos/prod";
    }
    @GetMapping("/listar")
    @ResponseBody
    public Iterable<Producto> readAll(){
        return productoService.readAll();
    }
    @GetMapping("/buscar/{id}")
    @ResponseBody
    public Producto buscar(@PathVariable Long id) {
        return productoService.read(id).orElse(null);
    }

    @PostMapping("/guardar")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> guardar(@RequestBody Producto producto) {
        Map<String, Object> response = new HashMap<>();

        try {
            Producto productoGuardado = productoService.create(producto);

            response.put("success", true);
            response.put("message", "Producto guardado correctamente");
            response.put("data", productoGuardado);

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            response.put("success", false);
            response.put("message", e.getMessage());

            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/eliminar/{id}")
    @ResponseBody
    public void eliminar(@PathVariable Long id) {
        productoService.delete(id);
    }
}
