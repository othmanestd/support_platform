package com.gestionTicket.ticket.repositories;

import com.gestionTicket.ticket.models.TableauDeBord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TableauDeBordRepository extends JpaRepository<TableauDeBord, Integer> {
}
