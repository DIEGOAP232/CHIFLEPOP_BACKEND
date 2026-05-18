package com.chiflepop.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.chiflepop.dto.ProductoDTO;
import com.chiflepop.model.Producto;
import com.chiflepop.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // LISTAR PRODUCTOS
    public List<ProductoDTO> listarProductos() {

        List<Producto> productos = productoRepository.findAll();

        return productos.stream().map(producto -> {

            ProductoDTO dto = new ProductoDTO();

            dto.setIdProducto(producto.getIdProducto());
            dto.setNombre(producto.getNombre());
            dto.setDescripcion(producto.getDescripcion());
            dto.setPrecio(producto.getPrecio());
            dto.setStock(producto.getStock());
            dto.setImagenUrl(producto.getImagenUrl());
            dto.setDisponible(producto.getDisponible());

            // categoria
            if (producto.getCategoria() != null) {dto.setCategoriaNombre( producto.getCategoria().getNombre()
);
            }

            return dto;

        }).collect(Collectors.toList());
    }

    // GUARDAR
    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    // BUSCAR POR ID
    public Producto obtenerProductoPorId(Integer id) {
        return productoRepository.findById(id).orElse(null);
    }

    // ACTUALIZAR
    public Producto actualizarProducto(Integer id, Producto productoActualizado) {

        Producto producto = productoRepository.findById(id).orElse(null);

        if (producto != null) {

            producto.setCategoria(productoActualizado.getCategoria());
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

    // ELIMINAR
    public void eliminarProducto(Integer id) {
        productoRepository.deleteById(id);
    }

    // LISTAR POR CATEGORIA
    public List<Producto> listarPorCategoria(Integer idCategoria) {
        return productoRepository.findByCategoriaIdCategoria(idCategoria);
    }
}