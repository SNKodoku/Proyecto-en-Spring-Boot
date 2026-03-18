package com.example.demo.controller;

import com.example.demo.model.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // INSERT
    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        return service.guardar(usuario);
    }

    // SELECT 1
    @GetMapping
    public List<Usuario> listar() {
        return service.obtenerTodos();
    }

    // SELECT 2
    @GetMapping("/buscar")
    public List<Usuario> buscar(@RequestParam String nombre) {
        return service.buscarPorNombre(nombre);
    }
}