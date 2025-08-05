package com.Alura.forohub.controller;

import com.Alura.forohub.dto.usuario.DatosAutenticacion;
import com.Alura.forohub.model.Usuario;
import com.Alura.forohub.infraestructura.security.DatosTokenJWT;
import com.Alura.forohub.infraestructura.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;


    @PostMapping
    public ResponseEntity iniciarSesion(@RequestBody @Valid DatosAutenticacion datos ){

        var authenticationToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.contrasenia());
        var autenticacion=manager.authenticate(authenticationToken);

        var tokenJWT =tokenService.generarToken((Usuario) autenticacion.getPrincipal());

        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }
}
