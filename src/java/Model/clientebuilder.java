/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author SAMSUNG
 */
public class clientebuilder {

    private int id;
    private String nome;
    private String email;
    private String cpf;
    private String rgm;
    private String senha;
    
    
    public clientebuilder comId (int id) {
        this.id = id;
        return this;
    }
    
    public clientebuilder comNome (String nome) {
        this.nome = nome;
        return this;
    }
    
    public clientebuilder comEmail(String email) {
        this.email = email;
        return this;
    }
    
    public clientebuilder comCpf (String cpf) {
        this.cpf = cpf;
        return this;
    }
    
    public clientebuilder comRgm (String rgm) {
        this.rgm = rgm;
        return this;
    }
    
    public clientebuilder comSenha (String senha) {
        this.senha = senha;
        return this;
    }
    
    public cliente constroi () {
        return new cliente (id,nome, email, cpf, rgm, senha);
    }

    
  
}