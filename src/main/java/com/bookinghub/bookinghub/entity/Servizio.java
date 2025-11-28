package com.bookinghub.bookinghub.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "servizio")
public class Servizio {

    @Id
    @GeneratedValue
    private Long id;
    private String nome;
    private String descrizione;
    private String localita;

    protected Servizio() {}

    public Servizio(String nome, String descrizione, String localita) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.localita = localita;
    }

    public Long getId() {
        return id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setLocalita(String localita) {
        this.localita = localita;
    }

    public String getLocalita() {
        return localita;
    }

    @Override
    public String toString() {
        return "Servizio{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", descrizione='" + descrizione + '\'' +
                ", localita='" + localita + '\'' +
                '}';
    }
}
