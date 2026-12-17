package br.com.ifba.produto.controller;

import br.com.ifba.produto.service.ProdutoIService;
import br.com.ifba.produto.entity.Produto;
import java.util.List;
import org.springframework.stereotype.Controller;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ProdutoController implements ProdutoIController {

    private final ProdutoIService produtoService;

    @Override
    public Produto save(Produto produto) {
        return produtoService.save(produto);
    }

    @Override
    public Produto update(Produto produto) {
        return produtoService.update(produto);
    }

    @Override
    public void delete(Produto produto) {
        produtoService.delete(produto);
    }

    @Override
    public Produto findById(Long id) {
        return produtoService.findById(id);
    }

    @Override
    public List<Produto> findAll() {
        return produtoService.findAll();
    }

    @Override
    public List<Produto> findByNome(String nome) {
        return produtoService.findByNome(nome);
    }
}