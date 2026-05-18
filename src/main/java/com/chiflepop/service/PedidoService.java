package com.chiflepop.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.chiflepop.dto.PedidoDTO;
import com.chiflepop.model.Pedido;
import com.chiflepop.repository.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    // LISTAR
    public List<PedidoDTO> listarPedidos() {
    	   List<Pedido> pedidos = pedidoRepository.findAll();

    	    return pedidos.stream().map(pedido -> {

    	        PedidoDTO dto = new PedidoDTO();

    	        dto.setIdPedido(pedido.getIdPedido());

    	        dto.setNombreUsuario(
    	            pedido.getUsuario().getNombre()
    	        );

    	        dto.setFechaPedido(pedido.getFechaPedido());

    	        dto.setEstado(pedido.getEstado());

    	        dto.setTotal(pedido.getTotal());

    	        dto.setMetodoPago(pedido.getMetodoPago());

    	        dto.setDireccionEntrega(
    	            pedido.getDireccionEntrega()
    	        );

    	        return dto;

    	    }).toList();
    }

    // GUARDAR
    public Pedido guardarPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    // OBTENER POR ID
    public Pedido obtenerPedidoPorId(Integer id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    // ACTUALIZAR
    public Pedido actualizarPedido(Integer id, Pedido pedidoActualizado) {

        Pedido pedido = pedidoRepository.findById(id).orElse(null);

        if (pedido != null) {

            pedido.setUsuario(pedidoActualizado.getUsuario());
            pedido.setFechaPedido(pedidoActualizado.getFechaPedido());
            pedido.setEstado(pedidoActualizado.getEstado());
            pedido.setTotal(pedidoActualizado.getTotal());
            pedido.setMetodoPago(pedidoActualizado.getMetodoPago());
            pedido.setDireccionEntrega(pedidoActualizado.getDireccionEntrega());

            return pedidoRepository.save(pedido);
        }

        return null;
    }

    // ELIMINAR
    public void eliminarPedido(Integer id) {
        pedidoRepository.deleteById(id);
    }
}