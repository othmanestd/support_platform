package com.gestionTicket.ticket.repositories;

import com.gestionTicket.ticket.models.Intervention;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterventionRepository extends JpaRepository<Intervention, Integer> {
}
