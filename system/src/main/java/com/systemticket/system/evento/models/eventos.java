package com.systemticket.system.evento.models;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//classe modelo 
@Entity(name = "Eventos")
public class eventos {
    //atributos essencias para armazenar os dados referentes aos eventos
    //classe que representa a tabela dos eventos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @Column(name = "name", nullable = false)
    String nome;
    @Column(name = "data")
    Date dataevento;
    @Column(name = "local")
    String local; 
    @Column(name = "ingressos")
    int qtdingressos;

    //getters e setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Date getDataevento() {
        return dataevento;
    }
    public void setDataevento(Date dataevento) {
        this.dataevento = dataevento;
    }
    public String getLocal() {
        return local;
    }
    public void setLocal(String local) {
        this.local = local;
    }
    public int getQtdingressos() {
        return qtdingressos;
    }
    public void setQtdingressos(int qtdingressos) {
        this.qtdingressos = qtdingressos;
    }
}
