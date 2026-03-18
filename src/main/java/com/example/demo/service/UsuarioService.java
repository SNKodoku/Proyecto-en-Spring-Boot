package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    // INSERT
    public Usuario guardar(Usuario usuario) {
        return repo.save(usuario);
    }

    // SELECT 1
    public List<Usuario> obtenerTodos() {
        return repo.findAll();
    }

    // SELECT 2
    public List<Usuario> buscarPorNombre(String nombre) {
        return repo.findByNombre(nombre);
    }
}