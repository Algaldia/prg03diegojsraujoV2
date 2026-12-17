package br.com.ifba.usuario.controller;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.service.UsuarioIService;
import java.util.List;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Controller
public class UsuarioController implements UsuarioIController {

    private final UsuarioIService usuarioService;

    public UsuarioController(UsuarioIService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Override
    public Usuario save(Usuario usuario) {
        return usuarioService.save(usuario);
    }

    @Override
    public Usuario update(Usuario usuario) {
        return usuarioService.update(usuario);
    }

    @Override
    public void delete(Usuario usuario) {
        usuarioService.delete(usuario);
    }

    @Override
    public Usuario findById(Long id) {
        return usuarioService.findById(id);
    }

    @Override
    public List<Usuario> findAll() {
        return usuarioService.findAll();
    }

    @Override
    public Usuario findByLogin(String login) {
        return usuarioService.findByLogin(login);
    }
    
    @Override
    public boolean autenticar(String login, String senha) {
        return usuarioService.autenticar(login, senha);
    }
}