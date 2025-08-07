package com.gestionTicket.ticket.repositories;

import com.gestionTicket.ticket.models.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket,Long> {
    List<Ticket> findByStatut(String statut);

    List<Ticket> findByPriorite(String priorite);
}
