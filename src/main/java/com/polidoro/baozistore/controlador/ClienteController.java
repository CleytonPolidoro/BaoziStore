package com.polidoro.baozistore.controlador;

import com.polidoro.baozistore.entidades.Cliente;
import com.polidoro.baozistore.servicos.ClienteServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/clientes")
public class ClienteController {

    @Autowired
    private ClienteServico servico;

    @PostMapping
    public ResponseEntity<Cliente> inserir(@RequestBody Cliente cliente){
        Cliente result = servico.inserir(cliente);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(result.getId()).toUri();
        return ResponseEntity.created(uri).body(result);

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Cliente> buscaPorId(@PathVariable Long id){
        Cliente result = servico.buscaPorId(id);
        return ResponseEntity.ok().body(result);
    }

    @GetMapping
    public ResponseEntity<Page<Cliente>> buscarTodos(Pageable pageable){
        Page<Cliente> result = servico.buscarTodos(pageable);
        return ResponseEntity.ok().body(result);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        servico.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
