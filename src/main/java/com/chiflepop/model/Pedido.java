package com.chiflepop.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_pedido")
    private Integer idPedido;
    
    @NotNull(message = "El usuario es obligatorio")
    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Column(name = "fecha_pedido")
    private LocalDateTime fechaPedido;
    
    @NotBlank(message = "El estado es obligatorio")
    @Column(name = "estado")
    private String estado;
    
    @NotNull(message = "El total es obligatorio")
    @Positive(message = "El total debe ser mayor a 0")
    @Column(name = "total")
    private BigDecimal total;
    
    @NotBlank(message = "El método de pago es obligatorio")
    @Column(name = "metodo_pago")
    private String metodoPago;
    
    @NotBlank(message = "La dirección es obligatoria")
    @Column(name = "direccion_entrega")
    private String direccionEntrega;
    
    @OneToMany(mappedBy = "pedido")
    @JsonIgnore
    private List<DetallePedido> detalles;

    // GETTERS

    public Integer getIdPedido() {
        return idPedido;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDateTime getFechaPedido() {
        return fechaPedido;
    }

    public String getEstado() {
        return estado;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    // SETTERS

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setFechaPedido(LocalDateTime fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }
    
}