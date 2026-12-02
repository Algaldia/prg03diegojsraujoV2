package br.com.ifba.usuario.service;

import br.com.ifba.usuario.entity.RepositorioUsuarioEmMemoria;
import br.com.ifba.usuario.entity.Usuario;

public class UsuarioService {

    private final RepositorioUsuarioEmMemoria repositorio;

    public UsuarioService(RepositorioUsuarioEmMemoria repositorio) {
        this.repositorio = repositorio;
    }

    public void cadastrar(Usuario usuario) {
        repositorio.cadastrar(usuario);
    }
}