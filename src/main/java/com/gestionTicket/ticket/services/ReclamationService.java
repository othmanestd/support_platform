package com.gestionTicket.ticket.services;

import com.gestionTicket.ticket.models.Reclamation;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface ReclamationService {
    Reclamation creerReclamationAutomatique(String description, String source);
    List<Reclamation> obtenirToutesReclamations();
    Reclamation obtenirReclamationParId(int id);
    List<Reclamation> obtenirReclamationsParSource(String source);
    void supprimerReclamation(int id);
}
