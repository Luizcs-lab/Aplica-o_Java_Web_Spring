package com.systemticket.system.evento.dtos;

import java.util.Date;
//classe para regras de entrada de dados

public record eventoRequestDTO(
        int id,
        String nome,
        Date dataevento,
        String local,
        int qtdingressos) {

}
