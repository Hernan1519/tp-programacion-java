package com.example.proyecto_java.Service;

import com.example.proyecto_java.model.Product;

import java.util.List;

public interface IServiceProducts {

    Product crearProduct (Product product);
    List<Product> filtroProducto(String nombre,Double precio);
    List<Product> verProductos();
    Product updateNombre(Long id,Product upd);
    Product deleteProducto(Long id);
}
