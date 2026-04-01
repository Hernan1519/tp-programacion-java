package com.example.proyecto_java.Service;

import com.example.proyecto_java.Repository.RepositoryProduct;
import com.example.proyecto_java.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceProduct implements IServiceProducts {
    private RepositoryProduct productRepository;

    public ServiceProduct(RepositoryProduct productRepository) {
        this.productRepository = productRepository;
    }

    public Product crearProduct(Product producto) {
        return this.productRepository.save(producto);
    }
    public List<Product> filtroProducto(String nombre, Double precio) {

        if (nombre == null || nombre.isBlank()) {
            return productRepository.findByPrecioGreaterThanEqual(precio);
        }

        if (precio == 0) {
            return productRepository.findByNombreContaining(nombre);
        }

        return productRepository.findByNombreContainingAndPrecioGreaterThanEqual(nombre, precio);
    }
    public List<Product> verProductos(){
        return productRepository.findAll();
    }

    public Product updateNombre(Long id,Product upd){
        Product updProducto=this.productRepository.findById(id).orElseThrow(()
                -> new RuntimeException("producto no encontrado"));

        if (upd.getNombre() == null || upd.getNombre().trim().isEmpty()) {
            throw new RuntimeException("El nombre no puede estar vacío");
        }
        updProducto.setNombre(upd.getNombre());

        if(upd.getPrecio() != null && upd.getPrecio()>0 ){
            updProducto.setPrecio(upd.getPrecio());
        }
        if (upd.getStock() != null && upd.getStock() >= 0){

            updProducto.setStock(upd.getStock());
        }

        this.productRepository.save(updProducto);
        return updProducto;
    }
    public  Product deleteProducto(Long id){
        Product elimProducto= this.productRepository.findById(id).orElseThrow(()
        -> new RuntimeException("Producto no encontrado"));

        this.productRepository.delete(elimProducto);
    return elimProducto;

    }
}

