package br.com.JoaoPedro.gestaoprodutos2026.ProdutoRepository;


import org.springframework.data.jpa.repository.JpaRepository;
import br.com.JoaoPedro.gestaoprodutos2026.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
