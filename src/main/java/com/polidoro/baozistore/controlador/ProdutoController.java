package com.polidoro.baozistore.controlador;

import com.polidoro.baozistore.entidades.Pedido;
import com.polidoro.baozistore.entidades.Produto;
import com.polidoro.baozistore.servicos.PedidoServico;
import com.polidoro.baozistore.servicos.ProdutoServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoServico servico;

    @PostMapping
    public ResponseEntity<Produto> inserir(@RequestBody Produto produto){
        Produto result = servico.inserir(produto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(result.getId()).toUri();
        return ResponseEntity.created(uri).body(result);

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Produto> buscaPorId(@PathVariable Long id){
        Produto result = servico.buscaPorId(id);
        return ResponseEntity.ok().body(result);
    }

    @GetMapping
    public ResponseEntity<Page<Produto>> buscarTodos(Pageable pageable){
        Page<Produto> result = servico.buscarTodos(pageable);
        return ResponseEntity.ok().body(result);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        servico.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
