package br.com.ifba.produto.service;

import br.com.ifba.produto.entity.Produto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import br.com.ifba.prg03diegojsraujoV2.Prg03diegojsraujoV2Application;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = Prg03diegojsraujoV2Application.class)
@Transactional
public class ProdutoServiceTeste {

    @Autowired
    private ProdutoService produtoService;

    @Test
    public void testarCadastro() {
        Produto produto = criarProduto("Arroz");

        Produto resultado = produtoService.save(produto);

        assertNotNull(resultado);
        assertNotNull(resultado.getCodigo());
        assertEquals("Arroz", resultado.getNome());
    }

    @Test
    public void testarAtualizacao() {
        Produto produto = produtoService.save(criarProduto("Arroz"));

        produto.setNome("Arroz Integral");

        Produto atualizado = produtoService.update(produto);

        assertEquals("Arroz Integral", atualizado.getNome());
    }

    @Test
    public void testarRemocao() {
        Produto produto = produtoService.save(criarProduto("Arroz"));

        produtoService.delete(produto);

        assertNull(produtoService.findById(produto.getCodigo()));
    }

    @Test
    public void testarBuscaPorId() {
        Produto cadastrado = produtoService.save(criarProduto("Arroz"));

        Produto encontrado = produtoService.findById(cadastrado.getCodigo());

        assertNotNull(encontrado);
        assertEquals("Arroz", encontrado.getNome());
        assertEquals(cadastrado.getCodigo(), encontrado.getCodigo());
    }

    @Test
    public void testarListagem() {
        produtoService.save(criarProduto("Arroz"));
        produtoService.save(criarProduto("Feijão"));

        List<Produto> produtos = produtoService.findAll();

        assertTrue(produtos.size() >= 2);
    }

    @Test
    public void testarBuscaPorNome() {
        produtoService.save(criarProduto("Arroz Integral"));
        produtoService.save(criarProduto("Feijão Carioca"));

        List<Produto> encontrados = produtoService.findByNome("Arroz");

        assertFalse(encontrados.isEmpty());
        assertTrue(encontrados.stream()
                .anyMatch(p -> p.getNome().equals("Arroz Integral")));
    }

    private Produto criarProduto(String nome) {
        Produto produto = new Produto();
        produto.setNome(nome);
        produto.setMarca("Marca Teste");
        produto.setPreco(25.50f);
        produto.setQuantidadeEstoque(10);
        produto.setLote("L001");
        produto.setDataValidade("2027-12-31");
        return produto;
    }
}