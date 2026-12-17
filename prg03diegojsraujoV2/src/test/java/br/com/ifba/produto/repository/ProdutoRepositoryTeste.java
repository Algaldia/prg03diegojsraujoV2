
package br.com.ifba.produto.repository;

import br.com.ifba.produto.entity.Produto;
import br.com.ifba.prg03diegojsraujoV2.Prg03diegojsraujoV2Application;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = Prg03diegojsraujoV2Application.class)
@Transactional
class ProdutoRepositoryTeste {

    @Autowired
    private ProdutoRepository produtoRepository;
    
    @BeforeEach
    void limparProdutos() {
        produtoRepository.deleteAll();
    }
    

    @Test
    void deveBuscarProdutosVisiveisComEstoqueOrdenadosPorNome() {
        Produto arroz = criarProduto("Arroz", true, 10);
        Produto feijao = criarProduto("Feijão", true, 5);
        Produto macarrao = criarProduto("Macarrão", true, 0);
        Produto oleo = criarProduto("Óleo", false, 8);

        produtoRepository.saveAll(List.of(arroz, feijao, macarrao, oleo));

        List<Produto> resultado =
                produtoRepository.buscarProdutosVisiveisEmEstoque();

        assertEquals(2, resultado.size());
        assertEquals("Arroz", resultado.get(0).getNome());
        assertEquals("Feijão", resultado.get(1).getNome());

        assertTrue(resultado.stream().allMatch(Produto::isEhVisivel));
        assertTrue(resultado.stream()
                .allMatch(produto -> produto.getQuantidadeEstoque() > 0));
    }

    private Produto criarProduto(String nome, boolean visivel, int quantidade) {
        Produto produto = new Produto();
        produto.setNome(nome);
        produto.setEhVisivel(visivel);
        produto.setQuantidadeEstoque(quantidade);
        return produto;
    }
}
