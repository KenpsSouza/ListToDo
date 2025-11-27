package com.List.ToDo.dto;

import com.List.ToDo.Entity.Usuario;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UsuarioDTO {
    private long id;
    @NotBlank (message = "Digite um nome válido" )
    private String nome;
    
    @Size(min = 6, max = 15, message = "A senha deve ter entre 6 e 15 caracteres" )
    private String senha;
    
    @NotBlank (message = "Digite um nome válido" )
    private String email;


    public UsuarioDTO() {}

    public UsuarioDTO(Usuario usuario) {
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
    }

    public UsuarioDTO(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
