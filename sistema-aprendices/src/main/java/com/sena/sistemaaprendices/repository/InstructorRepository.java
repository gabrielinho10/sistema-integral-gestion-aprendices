package com.sena.sistemaaprendices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sena.sistemaaprendices.model.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {

    long countByEstadoTrue();

}