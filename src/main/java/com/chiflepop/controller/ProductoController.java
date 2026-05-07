package com.chiflepop.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chiflepop.model.Producto;
import com.chiflepop.service.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> listarProductos() {
        return productoService.listarProductos();
    }
    
    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto) {
    	System.out.println(producto);
    	return productoService.guardarProducto(producto);
    }
    
    @GetMapping("/{id}")
    public Producto obtenerProductoPorId(@PathVariable Integer id) {
    	return productoService.obtenerProductoPorId(id);
    }
    
    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Integer id, @RequestBody Producto producto) {
    	return productoService.actualizarProducto(id, producto);
    }
    
    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Integer id) {
    	productoService.eliminarProducto(id);
    }
}