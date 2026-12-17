package br.com.ifba.usuario.controller;

import br.com.ifba.usuario.entity.Usuario;
import java.util.List;

public interface UsuarioIController {

    Usuario save(Usuario usuario);

    Usuario update(Usuario usuario);

    void delete(Usuario usuario);

    Usuario findById(Long id);

    List<Usuario> findAll();

    Usuario findByLogin(String login);
    
    boolean autenticar(String login, String senha);
}