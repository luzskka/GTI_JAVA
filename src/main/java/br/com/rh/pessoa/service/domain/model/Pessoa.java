package br.com.rh.pessoa.service.domain.model;

import java.time.Instant;
import java.util.Objects;

public class Pessoa {

    //atributos da classe
    private Long id;
    private String nome;
    private String email;
    private Instant criadoEm;



    // construtor vazio da classe
    public Pessoa() {
    }

    //construtor cheio
    public Pessoa(Long id, String nome, String email, Instant criadoEm) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.criadoEm = criadoEm;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Instant getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(Instant criadoEm) {
        this.criadoEm = criadoEm;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pessoa pessoa = (Pessoa) o;
        return Objects.equals(id, pessoa.id) && Objects.equals(nome, pessoa.nome) && Objects.equals(email, pessoa.email) && Objects.equals(criadoEm, pessoa.criadoEm);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, email, criadoEm);
    }

}