package com.chiflepop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chiflepop.model.Pedido;

public interface PedidoRepository  extends JpaRepository<Pedido, Integer> {

}
