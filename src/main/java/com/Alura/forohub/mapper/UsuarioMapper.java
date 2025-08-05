package com.Alura.forohub.mapper;

import com.Alura.forohub.dto.usuario.DetalleUsuario;
import com.Alura.forohub.dto.usuario.UsuarioDTO;
import com.Alura.forohub.model.Usuario;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UsuarioMapper {
    public Usuario dtoToUsuario(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setLogin(dto.login());
        usuario.setEmail(dto.email());
        usuario.setContrasenia(dto.password());
        return usuario;
    }

    public  DetalleUsuario usuarioToDto(Usuario usuario) {
        return new DetalleUsuario(usuario.getLogin(), usuario.getEmail());
    }

    public List<DetalleUsuario>usuarioToDtOList(List<Usuario>usuarios){
       return usuarios.stream()
               .map(this::usuarioToDto)
               .toList();
    }
}
