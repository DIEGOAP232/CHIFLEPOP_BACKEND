package com.chiflepop.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.chiflepop.dto.PedidoDTO;
import com.chiflepop.model.Pedido;
import com.chiflepop.service.PedidoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // GET
    @GetMapping
    public List<PedidoDTO> listarPedidos() {
        return pedidoService.listarPedidos();
    }

    // GET POR ID
    @GetMapping("/{id}")
    public Pedido obtenerPedidoPorId(@PathVariable Integer id) {
        return pedidoService.obtenerPedidoPorId(id);
    }

    // POST
    @PostMapping
    public Pedido guardarPedido(@Valid @RequestBody Pedido pedido) {
        return pedidoService.guardarPedido(pedido);
    }

    // PUT
    @PutMapping("/{id}")
    public Pedido actualizarPedido(
            @PathVariable Integer id,
            @Valid @RequestBody Pedido pedidoActualizado) {

        return pedidoService.actualizarPedido(id, pedidoActualizado);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void eliminarPedido(@PathVariable Integer id) {
        pedidoService.eliminarPedido(id);
    }
}
