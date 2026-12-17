
package br.com.ifba.infrastructure.dao;


import br.com.ifba.produto.entity.Produto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GenericDaoTest {
    
    private static class GenericDaoTeste
        extends GenericDao<Produto> {

        public GenericDaoTeste() {
            super(Produto.class);
        }
    }

    @Test
    public void deveLancarExcecaoAoSalvarObjetoNulo() {

        GenericDaoTeste dao = new GenericDaoTeste();

        RuntimeException excecao = assertThrows(
                RuntimeException.class,
                () -> dao.save(null)
        );

        assertEquals(
                "Erro ao salvar registro.",
                excecao.getMessage()
        );
    }
}
