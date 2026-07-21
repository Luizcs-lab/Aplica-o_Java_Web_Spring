package com.systemticket.system.evento.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @Column(name = "nomecliente")
    String nameClient;
    @Column(name = "cpf")    
    int cpf;
    @Column(name = "phonenumber")
    Number phonenumber;


}
