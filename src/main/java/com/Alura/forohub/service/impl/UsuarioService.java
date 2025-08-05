package com.Alura.forohub.service.impl;

import com.Alura.forohub.dto.usuario.DetalleUsuario;
import com.Alura.forohub.dto.usuario.UpdateUsuarioDTO;
import com.Alura.forohub.dto.usuario.UsuarioDTO;
import com.Alura.forohub.infraestructura.exception.myException.EmailDuplicadoException;
import com.Alura.forohub.infraestructura.exception.myException.UsuarioNoEncontradoException;
import com.Alura.forohub.mapper.UsuarioMapper;
import com.Alura.forohub.repository.IUsuarioRepository;
import com.Alura.forohub.service.IUsuarioService;
import com.Alura.forohub.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UsuarioService implements IUsuarioService {


    @Autowired
    private IUsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioMapper usuarioMapper;


    @Override
    public List<DetalleUsuario> listarUsuarios() {
        List<Usuario>usuarios=usuarioRepository.findAll();
        return usuarioMapper.usuarioToDtOList(usuarios);
    }

    @Override
    public Usuario crearUsuario(UsuarioDTO usuarioDTO) {

        // Validamos que el mail no exista
        if (usuarioRepository.existsByEmail(usuarioDTO.email())) {
            throw new EmailDuplicadoException(usuarioDTO.email());
        }

        Usuario usuario = usuarioMapper.dtoToUsuario(usuarioDTO);
        usuarioRepository.save(usuario);

        return usuario;
    }

    @Override
    public DetalleUsuario buscarUsuarioPorId(Long id) {
        return usuarioRepository.findById(id)
                .map(usuarioMapper::usuarioToDto)
                .orElseThrow(()->new UsuarioNoEncontradoException(id));
    }

    @Override
    public DetalleUsuario actualizarUsuario(Long id, UpdateUsuarioDTO updateUsuarioDTO) {
        Usuario usuario=usuarioRepository.findById(id)
                .orElseThrow(()->new UsuarioNoEncontradoException(id));

        if (updateUsuarioDTO.login() != null && !updateUsuarioDTO.login().isBlank())
            usuario.setLogin(updateUsuarioDTO.login());
        if (updateUsuarioDTO.email() != null)
            usuario.setEmail(updateUsuarioDTO.email());
        if (updateUsuarioDTO.password() != null)
            usuario.setContrasenia(updateUsuarioDTO.password());


        usuarioRepository.save(usuario);

        return usuarioMapper.usuarioToDto(usuario);
    }

    @Override
    public void eliminarUsuario(Long id) {
        Usuario usuario=usuarioRepository.findById(id)
                .orElseThrow(()->new UsuarioNoEncontradoException(id));
        usuarioRepository.delete(usuario);
    }
}
