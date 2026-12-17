package br.com.ifba.produto.service;

import br.com.ifba.produto.entity.Produto;
import br.com.ifba.produto.repository.ProdutoRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProdutoService implements ProdutoIService {

    private final ProdutoRepository produtoRepository;

    @Override
    public Produto save(Produto produto) {
        validarProduto(produto);
        Produto produtoSalvo = produtoRepository.save(produto);
        log.info("Produto cadastrado com sucesso: {}", produtoSalvo.getNome());
        return produtoSalvo;
    }

    @Override
    public Produto update(Produto produto) {
        validarProduto(produto);
        return produtoRepository.save(produto);
    }

    @Override
    public void delete(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }

        produtoRepository.delete(produto);
    }

    @Override
    public Produto findById(Long id) {
        return produtoRepository.findById(id).orElse(null);
    }

    @Override
    public List<Produto> findAll() {
        return produtoRepository.findAll();
    }

    @Override
    public List<Produto> findByNome(String nome) {
        return produtoRepository.findByNomeContainingIgnoreCase(nome);
    }

    private void validarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo.");
        }

        float preco = produto.getPreco();

        if (!Float.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException(
                "O preço deve ser um número válido e não negativo."
            );
        }

        BigDecimal valor = new BigDecimal(Float.toString(preco));

        if (valor.scale() > 2) {
            throw new IllegalArgumentException(
                "O preço deve ter no máximo duas casas decimais."
            );
        }
    }
}