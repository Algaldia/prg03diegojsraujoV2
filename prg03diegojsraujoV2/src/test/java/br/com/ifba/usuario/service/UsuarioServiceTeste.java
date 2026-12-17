
package br.com.ifba.usuario.service;

import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import br.com.ifba.prg03diegojsraujoV2.Prg03diegojsraujoV2Application;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = Prg03diegojsraujoV2Application.class)
@Transactional
class UsuarioServiceTeste {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void deveRetornarTrueQuandoLoginExistir() {
        Usuario usuario = new Usuario();
        usuario.setLogin("teste_login");
        usuario.setSenha("123456");

        usuarioRepository.save(usuario);

        assertTrue(usuarioService.existeLogin("teste_login"));
    }

    @Test
    void deveRetornarFalseQuandoLoginNaoExistir() {
        assertFalse(usuarioService.existeLogin("login_inexistente"));
    }
}

