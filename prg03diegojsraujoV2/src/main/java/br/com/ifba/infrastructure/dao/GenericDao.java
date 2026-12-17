
package br.com.ifba.infrastructure.dao;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import java.util.Objects;

public abstract class GenericDao<Entity extends PersistenceEntity>
        implements GenericIDao<Entity> {

    @PersistenceContext
    protected EntityManager em;

    private final Class<Entity> tipo;

    public GenericDao(Class<Entity> tipo) {
        this.tipo = tipo;
    }

    @Override
    @Transactional
    public Entity save(Entity objeto) {
        Objects.requireNonNull(objeto, "Erro ao salvar registro.");
        em.persist(objeto);
        return objeto;
    }

    @Override
    @Transactional
    public Entity update(Entity objeto) {
        return em.merge(objeto);
    }

    @Override
    @Transactional
    public void delete(Entity objeto) {
        Entity objetoGerenciado = em.contains(objeto)
                ? objeto
                : em.merge(objeto);

        em.remove(objetoGerenciado);
    }

    @Override
    @Transactional(readOnly = true)
    public Entity findById(Long id) {
        return em.find(tipo, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Entity> findAll() {
        String jpql = "SELECT e FROM "
                + tipo.getSimpleName() + " e";

        return em.createQuery(jpql, tipo).getResultList();
    }
}
