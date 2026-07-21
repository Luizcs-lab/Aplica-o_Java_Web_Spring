package com.systemticket.system.evento.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.systemticket.system.evento.models.eventos;
@Repository
//classe reponsável por fazer operações com o banco usando a classe modelo "eventos" 
//persistencia com o banco de dados 
//servirá para a classe de Service para persistir os dados(será instânciada)

public interface eventoRepository extends JpaRepository<eventos, Long>{
    //estrutura de dados para classe modelo em ordem de indice
    List<eventos> findbyname(String name);

    static eventos save() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }
    
}
