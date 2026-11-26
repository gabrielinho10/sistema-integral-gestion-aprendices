
package com.sena.sistemaaprendices.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.sistemaaprendices.model.Usuario;
import com.sena.sistemaaprendices.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarUsuario(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario registrarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Usuario actualizarUsuario(Long id, Usuario datosNuevos) {

        Usuario existente = buscarUsuario(id);

        if (existente == null) {
            return null;
        }

        existente.setNombres(datosNuevos.getNombres());
        existente.setApellidos(datosNuevos.getApellidos());
        existente.setCorreo(datosNuevos.getCorreo());
        existente.setTelefono(datosNuevos.getTelefono());
        existente.setEstado(datosNuevos.getEstado());

        return usuarioRepository.save(existente);
    }

    public boolean eliminarUsuario(Long id) {

        if (!usuarioRepository.existsById(id)) {
            return false;
        }

        usuarioRepository.deleteById(id);

        return true;
    }
}
