package com.Alura.forohub.controller;
import com.Alura.forohub.dto.usuario.DetalleUsuario;
import com.Alura.forohub.dto.usuario.UpdateUsuarioDTO;
import com.Alura.forohub.dto.usuario.UsuarioDTO;
import com.Alura.forohub.mapper.UsuarioMapper;
import com.Alura.forohub.service.impl.UsuarioService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import com.Alura.forohub.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/usuario")
@SecurityRequirement(name = "bearer-key")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private UsuarioMapper usuarioMapper;


    @PostMapping("/crear")
    public ResponseEntity<?> crearUsuario(@RequestBody @Valid UsuarioDTO usuarioDTO, UriComponentsBuilder uriBuilder) {
        Usuario usuario = usuarioService.crearUsuario(usuarioDTO);

        URI uri = uriBuilder.path("/usuario/{id}").buildAndExpand(usuario.getId()).toUri();
        DetalleUsuario detalleUsuario = usuarioMapper.usuarioToDto(usuario);


        return ResponseEntity.created(uri).body(detalleUsuario);
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<DetalleUsuario> actualizarUsuario(@RequestBody @Valid UpdateUsuarioDTO updateUsuarioDTO, @PathVariable Long id) {
        DetalleUsuario usuarioActualizado = usuarioService.actualizarUsuario(id, updateUsuarioDTO);
        return ResponseEntity.ok(usuarioActualizado);
    }

    @GetMapping("/findall")
    public ResponseEntity<List<DetalleUsuario>> listarUsuarios() {
        List<DetalleUsuario> usuarioList = usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarioList);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/findbyid/{id}")
    public ResponseEntity<DetalleUsuario> buscarUsuarioPorId(@PathVariable Long id) {
        DetalleUsuario usuario = usuarioService.buscarUsuarioPorId(id);
        return ResponseEntity.ok(usuario);
    }

}
