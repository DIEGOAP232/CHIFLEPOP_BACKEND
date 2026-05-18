package com.chiflepop.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.chiflepop.dto.CategoriaDTO;
import com.chiflepop.model.Categoria;
import com.chiflepop.service.CategoriaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
	
	private final CategoriaService categoriaService;
	
	public CategoriaController(CategoriaService categoriaService) {
		this.categoriaService = categoriaService;
	}
	
	@GetMapping
	public List<CategoriaDTO> listarCategoria(){
		return categoriaService.listarCategorias();
	}
	
	@PostMapping
	public Categoria guardarCategoria(@Valid@RequestBody Categoria categoria) {
		return categoriaService.guardarCategoria(categoria);
	}
	
	@PutMapping("/{id}")
	public Categoria actualizarCategoria(
	        @PathVariable Integer id,
	        @Valid @RequestBody Categoria categoria) {

	    return categoriaService.actualizarCategoria(id, categoria);
	}

}
