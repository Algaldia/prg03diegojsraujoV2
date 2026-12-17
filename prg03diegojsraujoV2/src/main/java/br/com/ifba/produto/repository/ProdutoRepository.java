
package br.com.ifba.produto.repository;

import br.com.ifba.produto.entity.Produto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByNomeContainingIgnoreCase(String nome);

    @Query("""
           SELECT p
           FROM Produto p
           WHERE p.ehVisivel = true
             AND p.quantidadeEstoque > 0
           ORDER BY p.nome ASC
           """)
    List<Produto> buscarProdutosVisiveisEmEstoque();
}
