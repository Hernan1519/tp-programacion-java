package com.example.proyecto_java.Repository;

import com.example.proyecto_java.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepositoryProduct extends JpaRepository <Product,Long> {


    List<Product> findByNombreContaining(String nombre);
    List<Product> findByPrecioGreaterThanEqual(Double precio);
    List<Product> findByNombreContainingAndPrecioGreaterThanEqual(String nombre, double precio);
}
