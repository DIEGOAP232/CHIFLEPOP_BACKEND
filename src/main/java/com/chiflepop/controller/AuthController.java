package com.chiflepop.controller;

import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

import com.chiflepop.security.JwtService;
import com.chiflepop.dto.LoginRequest;
import com.chiflepop.dto.RegisterRequest;
import com.chiflepop.model.Usuario;
import com.chiflepop.repository.UsuarioRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(
            UsuarioRepository usuarioRepository,
            BCryptPasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        Optional<Usuario> usuarioOptional =
                usuarioRepository.findByEmail(request.getEmail());

        if (usuarioOptional.isEmpty()) {
            return "Usuario no encontrado";
        }

        Usuario usuario = usuarioOptional.get();

        boolean passwordCorrecta =
                passwordEncoder.matches(
                        request.getPassword(),
                        usuario.getPassword());

        if (!passwordCorrecta) {
            return "Contraseña incorrecta";
        }

        // TOKEN CON EMAIL Y ROL
        String token =
                jwtService.generateToken(
                        usuario.getEmail(),
                        usuario.getRol());

        return token;
    }

    // REGISTER
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {

        Optional<Usuario> usuarioExistente =
                usuarioRepository.findByEmail(request.getEmail());

        if (usuarioExistente.isPresent()) {
            return "El correo ya existe";
        }

        Usuario usuario = new Usuario();

        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());

        // ENCRIPTAR PASSWORD
        usuario.setPassword(
                passwordEncoder.encode(request.getPassword()));

        usuario.setRol("CLIENTE");
        usuario.setActivo(true);

        usuarioRepository.save(usuario);

        return "Usuario registrado correctamente";
    }
}