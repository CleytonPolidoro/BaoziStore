package com.polidoro.baozistore.servicos;

import com.polidoro.baozistore.entidades.Cliente;
import com.polidoro.baozistore.entidades.Pedido;
import com.polidoro.baozistore.repositorios.ClienteRepositorio;
import com.polidoro.baozistore.repositorios.PedidoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PedidoServico {

    @Autowired
    private PedidoRepositorio repositorio;

    public Pedido inserir(Pedido pedido){
        return repositorio.save(pedido);
    }

    public Pedido buscaPorId(Long id) {
        return repositorio.findById(id).get();
    }

    public Page<Pedido> buscarTodos(Pageable pageable){
        return repositorio.findAll(pageable);
    }

    public void deletar(Long id){
        repositorio.deleteById(id);
    }
}
