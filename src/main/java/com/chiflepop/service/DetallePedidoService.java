package com.chiflepop.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.chiflepop.dto.DetallePedidoDTO;
import com.chiflepop.model.DetallePedido;
import com.chiflepop.repository.DetallePedidoRepository;

@Service
public class DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;

    public DetallePedidoService(DetallePedidoRepository detallePedidoRepository) {
        this.detallePedidoRepository = detallePedidoRepository;
    }

    // LISTAR
    public List<DetallePedidoDTO> listarDetalles() {

        List<DetallePedido> detalles = detallePedidoRepository.findAll();

        return detalles.stream().map(detalle -> {

            DetallePedidoDTO dto = new DetallePedidoDTO();

            dto.setIdDetalle(detalle.getIdDetalle());

            dto.setNombreProducto(
                detalle.getProducto().getNombre()
            );

            dto.setCantidad(detalle.getCantidad());

            dto.setPrecioUnitario(
                detalle.getPrecioUnitario()
            );

            return dto;

        }).toList();
    }

    // GUARDAR
    public DetallePedido guardarDetalle(DetallePedido detallePedido) {
        return detallePedidoRepository.save(detallePedido);
    }

    // OBTENER POR ID
    public DetallePedido obtenerDetallePorId(Integer id) {
        return detallePedidoRepository.findById(id).orElse(null);
    }

    // ACTUALIZAR
    public DetallePedido actualizarDetalle(Integer id, DetallePedido detalleActualizado) {

        DetallePedido detalle = detallePedidoRepository.findById(id).orElse(null);

        if (detalle != null) {

            detalle.setPedido(detalleActualizado.getPedido());
            detalle.setProducto(detalleActualizado.getProducto());
            detalle.setCantidad(detalleActualizado.getCantidad());
            detalle.setPrecioUnitario(detalleActualizado.getPrecioUnitario());

            return detallePedidoRepository.save(detalle);
        }

        return null;
    }

    // ELIMINAR
    public void eliminarDetalle(Integer id) {
        detallePedidoRepository.deleteById(id);
    }
}
