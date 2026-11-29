package com.polidoro.baozistore.repositorios;

import com.polidoro.baozistore.entidades.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {
}
