package com.chiflepop.service;

import java.util.List; 

import org.springframework.stereotype.Service;

import com.chiflepop.dto.CategoriaDTO;
import com.chiflepop.model.Categoria;
import com.chiflepop.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaDTO> listarCategorias() {

        List<Categoria> categorias = categoriaRepository.findAll();

        return categorias.stream().map(categoria -> {

            CategoriaDTO dto = new CategoriaDTO();

            dto.setIdCategoria(categoria.getIdCategoria());
            dto.setNombre(categoria.getNombre());
            dto.setDescripcion(categoria.getDescripcion());

            return dto;

        }).toList();
    }

    public Categoria guardarCategoria(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
    
    public Categoria actualizarCategoria(
            Integer id,
            Categoria categoriaActualizada) {

        Categoria categoria = categoriaRepository
                .findById(id)
                .orElse(null);

        if (categoria != null) {

            categoria.setNombre(
                    categoriaActualizada.getNombre());

            categoria.setDescripcion(
                    categoriaActualizada.getDescripcion());

            return categoriaRepository.save(categoria);
        }

        return null;
    }
    
    public void eliminarCategoria(Integer id) {
        categoriaRepository.deleteById(id);
    }
}
