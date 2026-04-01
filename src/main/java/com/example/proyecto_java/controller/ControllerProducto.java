package com.example.proyecto_java.controller;

import com.example.proyecto_java.Service.IServiceProducts;
import com.example.proyecto_java.Service.ServiceProduct;
import com.example.proyecto_java.model.Product;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.util.List;

@RestController
public class ControllerProducto {
    private IServiceProducts service;

    public ControllerProducto (IServiceProducts service){
        this.service=service;
    }
    @PostMapping("/product")
    public Product crearProduct(@RequestBody Product product){
        return this.service.crearProduct(product);
    }
    @GetMapping("/filtro")
    public List<Product> filtroProducts(@RequestParam (required = false) String nombre,
                                      @RequestParam(required = false,defaultValue = "0") Double precio){

        return this.service.filtroProducto(nombre,precio);
    }
    @GetMapping ("/get")
    public  List<Product> getProductos(){

        return this.service.verProductos();
    }

    @PutMapping("/update/{id}")
    public Product updateProduct(@PathVariable Long id,@RequestBody Product updnombre){
        return this.service.updateNombre(id,updnombre);
    }
    @DeleteMapping("/delete/{id}")
    public Product deleteProduct(@PathVariable long id){
        return this.service.deleteProducto(id);
    }


}
