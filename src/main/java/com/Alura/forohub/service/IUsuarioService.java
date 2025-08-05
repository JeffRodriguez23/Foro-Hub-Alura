package com.Alura.forohub.service;

import com.Alura.forohub.dto.usuario.DetalleUsuario;
import com.Alura.forohub.dto.usuario.UpdateUsuarioDTO;
import com.Alura.forohub.dto.usuario.UsuarioDTO;
import com.Alura.forohub.model.Usuario;

import java.util.List;

public interface IUsuarioService {

     Usuario crearUsuario(UsuarioDTO usuarioDTO);
     DetalleUsuario buscarUsuarioPorId(Long id);
     DetalleUsuario actualizarUsuario(Long id , UpdateUsuarioDTO updateUsuarioDTO);
     List<DetalleUsuario>listarUsuarios();
     void eliminarUsuario (Long id);



}
