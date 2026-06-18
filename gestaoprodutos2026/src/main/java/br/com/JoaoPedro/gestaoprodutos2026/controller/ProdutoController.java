package br.com.JoaoPedro.gestaoprodutos2026.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.JoaoPedro.gestaoprodutos2026.model.Produto;
import br.com.JoaoPedro.gestaoprodutos2026.services.ProdutoService;
import br.com.JoaoPedro.gestaoprodutos2026.services.ValidaIdService;
import br.com.JoaoPedro.gestaoprodutos2026.exceptions.RequisicaoInvalidaException;
import br.com.JoaoPedro.gestaoprodutos2026.exceptions.ResourceNotFoundException;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @Autowired
    private ValidaIdService valida;

    @GetMapping(value="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
public Produto findById(@PathVariable (value = "id") String id) throws Exception{

if(!valida.validaId(id)) {
throw new RequisicaoInvalidaException("ID não é Válido");
}

Long idBD = valida.convertToLong(id);

return service.buscarPorId(idBD);

}

@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public List<Produto> findAllProdutos(){

return service.buscarTodos();

}

@PostMapping(produces=MediaType.APPLICATION_JSON_VALUE,
consumes=MediaType.APPLICATION_JSON_VALUE)

public Produto create(@RequestBody Produto produto) {

return service.criar(produto);
}

@PutMapping(produces=MediaType.APPLICATION_JSON_VALUE,
consumes=MediaType.APPLICATION_JSON_VALUE)

public Produto update(@RequestBody Produto produto) {

return service.atualizar(produto);

}

@DeleteMapping(value="/{id}")
public ResponseEntity<?> delete(@PathVariable (value = "id") String id)

throws Exception{

if(!valida.validaId(id)) {
throw new ResourceNotFoundException("ID não é Válido"); }

Long idBD = valida.convertToLong(id);

service.deletar(idBD);
return ResponseEntity.noContent().build();

}

}