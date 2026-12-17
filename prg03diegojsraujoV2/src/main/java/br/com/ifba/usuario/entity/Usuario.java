/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.entity;
import br.com.ifba.usuario.interfaces.Autenticavel;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import javax.swing.JOptionPane;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

/**
 *
 * @author guest
 */
@Entity
@Table(name = "usuarios")
public class Usuario extends Pessoa implements Autenticavel{
    
    //Criando atributos da classe
    @Enumerated(EnumType.STRING)
    private Cargo cargo;
    private String login;
    private String senha;
    
    public Usuario(){
    
    }
    
    //adicionaro sobrecarga no contrutor
    public Usuario(String nome, String cpf, String genero, String dataNascimento, String telefone, Cargo cargo, String login, String senha){
        super(nome, cpf, genero, dataNascimento, telefone);
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public void setCargo(String cargo) {
        if(cargo.equals("Gerente")){
            this.cargo = Cargo.GERENTE;
        } else if(cargo.equals("Estoquista")){
            this.cargo = Cargo.ESTOQUISTA;
        } else {
            this.cargo = Cargo.REPOSITOR;
        }
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    @Override
    public boolean autenticar(String login, String senha) {
        return this.login != null
                && this.senha != null
                && this.login.equals(login)
                && this.senha.equals(senha);
    }
    
    @Override
    public boolean apagarConta(){
        JOptionPane.showMessageDialog(null, "Não é possivel apagar conta");
        return false;
    }
    
    public static boolean processar(Autenticavel pessoa, String login, String senha){
        return pessoa.autenticar(login, senha);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Usuario usuario = (Usuario) o;

        return this.getCpf() != null
            ? this.getCpf().equals(usuario.getCpf())
            : usuario.getCpf() == null;
    }
    
    @Override
    public int hashCode(){
        return this.getCpf() != null ? this.getCpf().hashCode() : 0;
    }
    
}
