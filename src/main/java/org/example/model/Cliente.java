package org.example.model;


import org.springframework.cglib.core.Local;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotEmpty;
import java.time.LocalDateTime;



@Document
public class Cliente {

    @Id
    private String id;
    @NotEmpty
    private String nome;
    @NotEmpty
    private String email;
    @NotEmpty
    private String telefone;
    @NotEmpty
    private String cpfCnpj;
    @NotEmpty
    private String endereco;
    @NotEmpty
    private LocalDateTime createdAt;


    public String getId() { return id;}

    public void setId(String id) { this.id = id; }

    public String getNome() {return nome;}

    public void setNome(String nome) { this.nome = nome;}

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getCpfCnpj() { return cpfCnpj; }

    public void setCpfCnpj(String cpfCnpj) { this.cpfCnpj = cpfCnpj; }

    public String getTelefone() { return telefone; }

    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEndereco() { return endereco; }

    public void setEndereco(String endereco) { this.endereco = endereco; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }


}
