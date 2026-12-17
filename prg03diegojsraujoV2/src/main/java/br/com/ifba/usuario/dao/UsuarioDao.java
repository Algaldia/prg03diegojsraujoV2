package br.com.ifba.usuario.dao;

import br.com.ifba.infrastructure.dao.GenericDao;
import br.com.ifba.usuario.entity.Usuario;
import jakarta.persistence.NoResultException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class UsuarioDao extends GenericDao<Usuario>
        implements UsuarioIDao {

    public UsuarioDao() {
        super(Usuario.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario findByLogin(String login) {
        try {
            String jpql = "SELECT u FROM Usuario u WHERE u.login = :login";

            return em.createQuery(jpql, Usuario.class)
                    .setParameter("login", login)
                    .getSingleResult();

        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            throw new RuntimeException(
                    "Erro ao buscar usuário pelo login.", e
            );
        }
    }
}