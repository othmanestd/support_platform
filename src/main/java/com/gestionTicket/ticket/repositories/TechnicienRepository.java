package com.gestionTicket.ticket.repositories;

import com.gestionTicket.ticket.models.Technicien;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TechnicienRepository extends JpaRepository<Technicien, Integer> {
}
