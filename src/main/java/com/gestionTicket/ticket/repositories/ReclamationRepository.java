package com.gestionTicket.ticket.repositories;

import com.gestionTicket.ticket.models.Reclamation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReclamationRepository extends JpaRepository<Reclamation, Integer> {
}
