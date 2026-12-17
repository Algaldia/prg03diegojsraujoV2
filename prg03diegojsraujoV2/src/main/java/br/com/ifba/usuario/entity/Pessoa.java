/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author guest
 */
@Getter
@Setter
@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Pessoa extends PersistenceEntity{
    
    private String nome;
    private String cpf;
    private String genero;
    private String dataNascimento;
    private String telefone;
    protected boolean visivel;
    
    public Pessoa(){
        this.visivel = true;
    }
    
    public Pessoa(String nome, String cpf, String genero, String dataNascimento, String telefone){
        this.nome = nome;
        this.cpf = cpf;
        this.genero =  genero;
        this.dataNascimento = dataNascimento;
        this.telefone = telefone;
        this.visivel = true;
    }
    
    public boolean apagarConta(){
        this.visivel = false;
        return true;
    }
    
}
