package br.com.JoaoPedro.gestaoprodutos2026.services;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.JoaoPedro.gestaoprodutos2026.ProdutoRepository.ProdutoRepository;
import br.com.JoaoPedro.gestaoprodutos2026.exceptions.ResourceNotFoundException;
import br.com.JoaoPedro.gestaoprodutos2026.model.Produto;

@Service
public class ProdutoService {

    private Logger logger = Logger.getLogger(ProdutoService.class.getName());

    @Autowired
    ProdutoRepository repository;

    public Produto buscarPorId(Long id) {
        logger.info("Procurando um produto pelo ID!");
        return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Não há registros para esse ID"));
    }

    public List<Produto> buscarTodos() {
        logger.info("Buscando Lista de Produtos");
        return repository.findAll();
    }

    public Produto criar(Produto produto) {
        logger.info("Criando uma nova entidade na base de dados");
        return repository.save(produto);
    }

    public Produto atualizar(Produto produto) {
        var entity = repository.findById(produto.getId()).orElseThrow(()-> new ResourceNotFoundException("Não há registros para esse ID"));

        entity.setNome(produto.getNome());
        entity.setDescricao(produto.getDescricao());
        entity.setPreco(produto.getPreco());
        entity.setQuantidade(produto.getQuantidade());
        entity.setPeso(produto.getPeso());
        entity.setTamanho(produto.getTamanho());

        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Removendo Entidade na Base de Dados ID..: " + id);
        var entity = repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Não há Registros com esse ID"));
        repository.delete(entity);
    }
}