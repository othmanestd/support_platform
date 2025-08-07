package com.gestionTicket.ticket.repositories;

import com.gestionTicket.ticket.models.Departement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartementRepository  extends JpaRepository<Departement, Integer> {

}
