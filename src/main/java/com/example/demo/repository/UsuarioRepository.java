package com.example.demo.repository;

import com.example.demo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // SELECT por nombre
    List<Usuario> findByNombre(String nombre);

    // SELECT por email
    Usuario findByEmail(String email);
}