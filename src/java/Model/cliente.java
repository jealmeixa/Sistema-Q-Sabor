/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author thais
 */
public class cliente {
    private int id;
    private String nome;
    private String email;
    private String cpf;
    private String rgm;
    private String senha;

    public cliente() {
    }
    
    public cliente(int id, String nome, String email, String cpf, String rgm, String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.rgm = rgm;
        this.senha = senha;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public void setNome(String p_nome) {
        this.nome = p_nome;
    }

    public void setEmail(String p_email) {
        this.email = p_email;
    }

    public void setCpf(String p_cpf) {
        this.cpf = p_cpf;
    }

    public void setRgm(String p_rgm) {
        this.rgm = p_rgm;
    }

    public void setSenha(String p_senha) {
        this.senha = p_senha;
    }

    public int getId() {
        return id;
    }
    
    public String getNome() {
        return this.nome;
    }

    public String getEmail() {
        return this.email;
    }

    public String getCpf() {
        return this.cpf;
    }

    public String getRgm() {
        return this.rgm;
    }

    public String getSenha() {
        return this.senha;
    }
    
}
