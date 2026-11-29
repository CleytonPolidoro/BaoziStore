package com.polidoro.baozistore.repositorios;

import com.polidoro.baozistore.entidades.Cliente;
import com.polidoro.baozistore.entidades.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepositorio extends JpaRepository<Pedido, Long> {
}
