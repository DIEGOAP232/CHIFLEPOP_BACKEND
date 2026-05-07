package com.chiflepop.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.chiflepop.model.Producto;
import com.chiflepop.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }
    
    public Producto guardarProducto(Producto producto) {
    	return productoRepository.save(producto);
    }
    
    public Producto obtenerProductoPorId(Integer id) {
    	return productoRepository.findById(id).orElse(null);
    }
    
    public Producto actualizarProducto(Integer id, Producto productoActualizado) {

        Producto producto = productoRepository.findById(id).orElse(null);

        if (producto != null) {

            producto.setIdCategoria(productoActualizado.getIdCategoria());
            producto.setNombre(productoActualizado.getNombre());
            producto.setDescripcion(productoActualizado.getDescripcion());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setStock(productoActualizado.getStock());
            producto.setImagenUrl(productoActualizado.getImagenUrl());
            producto.setDisponible(productoActualizado.getDisponible());

            return productoRepository.save(producto);
        }

        return null;
    }
    
    public void eliminarProducto(Integer id) {
    	productoRepository.deleteById(id);
    }
}