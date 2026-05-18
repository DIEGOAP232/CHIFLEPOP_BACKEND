package com.chiflepop.model;

import java.time.LocalDateTime; 
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_usuario")
    private Integer idUSuario;
    
    @NotBlank(message = "El Nombre es obligatorio")
    @Column(name ="nombre")
    private String nombre;
    
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Correo invalido")
    @Column(name = "email")
    private String email;
    
    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 10, message = "La contraseña debe tener mínimo 10 caracteres")
    @Column(name = "password")
    private String password;
    
    @NotBlank(message = "El rol es obligatorio")
    @Column(name = "rol")
    private String rol;

    @NotNull(message = "El estado activo es obligatorio")
    @Column(name = "activo")
    private Boolean activo;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;

    @OneToMany(mappedBy = "usuario")
    @JsonIgnore
    private List<Pedido> pedidos;

    public Usuario() {
    }

    public Usuario(Integer idUSuario, String nombre, String email, String password, String rol, Boolean activo,
            LocalDateTime fechaRegistro) {

        this.idUSuario = idUSuario;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.rol = rol;
        this.activo = activo;
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getIdUSuario() {
        return idUSuario;
    }

    public void setIdUSuario(Integer idUSuario) {
        this.idUSuario = idUSuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
}