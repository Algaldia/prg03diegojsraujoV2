
package br.com.ifba.produto.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "produtos")
public class Produto extends PersistenceEntity {

    @Column(name = "nome", nullable = false)
    private String nome;

    // private List<Fornecedor> fornecedores;
    // private List<TipoDeProduto> tipos;

    @Column(name = "eh_visivel")
    private boolean ehVisivel;

    @Column(name = "data_validade")
    private String dataValidade;

    @Column(name = "lote")
    private String lote;

    @Column(name = "quantidade_estoque", nullable = false)
    private int quantidadeEstoque;

    @Column(name = "marca")
    private String marca;

    @Column(name = "preco")
    private float preco;

    public Produto() {
        ehVisivel = true;
    }

    public Produto(Long codigo) {
        super(codigo);
        ehVisivel = true;
    }
}
