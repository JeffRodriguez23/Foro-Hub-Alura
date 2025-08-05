package com.Alura.forohub.repository;

import com.Alura.forohub.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IUsuarioRepository extends JpaRepository<Usuario,Long> {

    boolean existsByEmail(String email);

    UserDetails findByLogin(String login);

    Optional<Usuario> findUsuarioByLogin(String login);
}
