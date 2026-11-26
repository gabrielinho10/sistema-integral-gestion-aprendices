
package com.sena.sistemaaprendices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sena.sistemaaprendices.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
