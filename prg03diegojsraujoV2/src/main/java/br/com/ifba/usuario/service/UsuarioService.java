package br.com.ifba.usuario.service;

import br.com.ifba.usuario.dao.UsuarioIDao;
import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService implements UsuarioIService {

    private final UsuarioIDao usuarioDao;

    public UsuarioService(UsuarioIDao usuarioDao) {
        this.usuarioDao = usuarioDao;
    }

    @Override
    public Usuario save(Usuario usuario) {
        return usuarioDao.save(usuario);
    }

    @Override
    public Usuario update(Usuario usuario) {
        return usuarioDao.update(usuario);
    }

    @Override
    public void delete(Usuario usuario) {
        usuarioDao.delete(usuario);
    }

    @Override
    public Usuario findById(Long id) {
        return usuarioDao.findById(id);
    }

    @Override
    public List<Usuario> findAll() {
        return usuarioDao.findAll();
    }

    @Override
    public Usuario findByLogin(String login) {
        return usuarioDao.findByLogin(login);
    }
    
    @Override
    public boolean autenticar(String login, String senha) {
        Usuario usuario = usuarioDao.findByLogin(login);

        return usuario != null && usuario.autenticar(login, senha);
    }
}