package com.polidoro.baozistore.controlador;

import com.polidoro.baozistore.entidades.Cliente;
import com.polidoro.baozistore.entidades.Pedido;
import com.polidoro.baozistore.servicos.ClienteServico;
import com.polidoro.baozistore.servicos.PedidoServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/pedidos")
public class PedidoController {


    @Autowired
    private PedidoServico servico;

    @PostMapping
    public ResponseEntity<Pedido> inserir(@RequestBody Pedido pedido){
        Pedido result = servico.inserir(pedido);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(result.getId()).toUri();
        return ResponseEntity.created(uri).body(result);

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Pedido> buscaPorId(@PathVariable Long id){
        Pedido result = servico.buscaPorId(id);
        return ResponseEntity.ok().body(result);
    }

    @GetMapping
    public ResponseEntity<Page<Pedido>> buscarTodos(Pageable pageable){
        Page<Pedido> result = servico.buscarTodos(pageable);
        return ResponseEntity.ok().body(result);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        servico.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
