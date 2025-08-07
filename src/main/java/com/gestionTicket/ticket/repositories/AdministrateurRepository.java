package com.gestionTicket.ticket.repositories;

import com.gestionTicket.ticket.models.Administrateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministrateurRepository extends JpaRepository<Administrateur, Integer> {
}
