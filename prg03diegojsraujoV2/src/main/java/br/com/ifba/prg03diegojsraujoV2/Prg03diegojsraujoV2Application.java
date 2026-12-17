package br.com.ifba.prg03diegojsraujoV2;

import br.com.ifba.login.view.TelaLogin;
import javax.swing.SwingUtilities;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "br.com.ifba")
@EnableJpaRepositories(basePackages = "br.com.ifba")
@EntityScan(basePackages = "br.com.ifba")
public class Prg03diegojsraujoV2Application {

    public static void main(String[] args) {
        SpringApplication application
                = new SpringApplication(Prg03diegojsraujoV2Application.class);

        application.setHeadless(false);
        
        application.setAdditionalProfiles("desktop");

        ConfigurableApplicationContext context = application.run(args);

        SwingUtilities.invokeLater(() -> {
            TelaLogin telaLogin = context.getBean(TelaLogin.class);
            telaLogin.setVisible(true);
        });
    }
}