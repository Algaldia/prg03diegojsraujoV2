package br.com.ifba.produto.dao;

import br.com.ifba.infrastructure.dao.GenericDao;
import br.com.ifba.produto.entity.Produto;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class ProdutoDao extends GenericDao<Produto>
        implements ProdutoIDao {

    public ProdutoDao() {
        super(Produto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Produto> findByNome(String nome) {
        String jpql = "SELECT p FROM Produto p "
                + "WHERE LOWER(p.nome) LIKE LOWER(:nome)";

        return em.createQuery(jpql, Produto.class)
                .setParameter("nome", "%" + nome + "%")
                .getResultList();
    }
}