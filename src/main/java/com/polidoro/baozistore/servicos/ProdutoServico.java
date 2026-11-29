package com.polidoro.baozistore.servicos;

import com.polidoro.baozistore.entidades.Pedido;
import com.polidoro.baozistore.entidades.Produto;
import com.polidoro.baozistore.repositorios.PedidoRepositorio;
import com.polidoro.baozistore.repositorios.ProdutoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProdutoServico {


    @Autowired
    private ProdutoRepositorio repositorio;

    public Produto inserir(Produto pedido){
        return repositorio.save(pedido);
    }

    public Produto buscaPorId(Long id) {
        return repositorio.findById(id).get();
    }

    public Page<Produto> buscarTodos(Pageable pageable){
        return repositorio.findAll(pageable);
    }

    public void deletar(Long id){
        repositorio.deleteById(id);
    }

}
