package com.gestionTicket.ticket.repositories;

import com.gestionTicket.ticket.models.FeedBack;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedBackRepository extends JpaRepository<FeedBack, Integer> {
}
