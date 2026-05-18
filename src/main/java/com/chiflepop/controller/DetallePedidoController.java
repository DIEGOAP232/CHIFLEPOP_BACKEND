package com.chiflepop.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.chiflepop.dto.DetallePedidoDTO;
import com.chiflepop.model.DetallePedido;
import com.chiflepop.service.DetallePedidoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/detalle-pedido")
public class DetallePedidoController {

    private final DetallePedidoService detallePedidoService;

    public DetallePedidoController(DetallePedidoService detallePedidoService) {
        this.detallePedidoService = detallePedidoService;
    }

    // GET
    @GetMapping
    public List<DetallePedidoDTO> listarDetalles() {
        return detallePedidoService.listarDetalles();
    }

    // GET POR ID
    @GetMapping("/{id}")
    public DetallePedido obtenerDetallePorId(@PathVariable Integer id) {
        return detallePedidoService.obtenerDetallePorId(id);
    }

    // POST
    @PostMapping
    public DetallePedido guardarDetalle(@Valid @RequestBody DetallePedido detallePedido) {
        return detallePedidoService.guardarDetalle(detallePedido);
    }

    // PUT
    @PutMapping("/{id}")
    public DetallePedido actualizarDetalle(
            @PathVariable Integer id,
            @Valid @RequestBody DetallePedido detalleActualizado) {

        return detallePedidoService.actualizarDetalle(id, detalleActualizado);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void eliminarDetalle(@PathVariable Integer id) {
        detallePedidoService.eliminarDetalle(id);
    }
}
