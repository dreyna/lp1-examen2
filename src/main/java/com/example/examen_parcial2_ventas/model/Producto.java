package com.example.examen_parcial2_ventas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;


import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "PRODUCTOS",
    uniqueConstraints = {
        @UniqueConstraint(name = "UK_PRODUCTO_NOMBRE", columnNames = "NOMBRE")
    }
)
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NOMBRE", nullable = false, unique = true)
    private String nombre;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @Column(name = "PRECIO")
    private BigDecimal precio;

    @ManyToOne
    @JoinColumn(name="CATEGORIA_ID")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name="PROVEEDOR_ID")
    private Proveedor proveedor;



}
