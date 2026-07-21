package com.systemticket.system.evento.services;

import java.util.List;
import org.springframework.stereotype.Service;

import com.systemticket.system.evento.dtos.eventoRequestDTO;
import com.systemticket.system.evento.models.eventos;
import com.systemticket.system.evento.repositories.eventoRepository;

import jakarta.transaction.Transactional;

@Service
public class eventoService {
    private final eventoRepository repository ;
//construtor para injeção de dependencia
    public eventoService(eventoRepository repository) {
        this.repository = repository;
    }

    // método que retorna o nome do evento por meio do repository
    public List<eventos> findbyname(String name) {
        return repository.findbyname(name);
    }

    // Método para realizar venda dos ingressos
    public List<eventos> BuyTicket(int qtdingressos) {
        return null;

    }
    @Transactional
    public eventos salvarEventos(eventoRequestDTO dto){
        //--Regras de negócios e validações
        //Validar os dados de entrada
        //-> verifica as entradas de dados por meio de DTO para 
        // converter os mesmos para a entidade do banco
        if(dto.nome()==null|| dto.nome().isEmpty()){
            throw new IllegalArgumentException("O nome do evento precisa constar");

        }
        if(dto.dataevento()==null){
            throw new IllegalArgumentException("Deve haver uma data para o evento");    
        }
        if(dto.local()==null||dto.local().isEmpty()){
            throw new IllegalArgumentException("Deve ter um local para o evento");
        }
        if(dto.qtdingressos()<0){
            throw new IllegalArgumentException("Número de ingresso não pode ser menor que 0");
        }
        //Conversão das entradas para entidade de classe modelo após validações
        eventos evento =new eventos();
        evento.setNome(dto.nome());
        evento.setDataevento(dto.dataevento());
        evento.setLocal(dto.local());
        evento.setQtdingressos(dto.qtdingressos());

        return eventoRepository.save();
    }
    

}
