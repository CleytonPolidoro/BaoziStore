package com.polidoro.baozistore.repositorios;

import com.polidoro.baozistore.entidades.Pedido;
import com.polidoro.baozistore.entidades.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepositorio extends JpaRepository<Produto, Long> {
}
