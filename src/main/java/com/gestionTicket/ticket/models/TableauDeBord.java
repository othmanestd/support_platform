package com.gestionTicket.ticket.models;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class TableauDeBord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Relation avec les tickets (liste de tickets à afficher)
    @OneToMany
    private List<Ticket> listeTickets;

    // Constructeurs
    public TableauDeBord() {}

    public TableauDeBord(List<Ticket> listeTickets) {
        this.listeTickets = listeTickets;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Ticket> getListeTickets() {
        return listeTickets;
    }

    public void setListeTickets(List<Ticket> listeTickets) {
        this.listeTickets = listeTickets;
    }

    // Méthodes
    public void afficherTicketsParStatut() {
    }

    public void afficherTicketsParDepartement() {
    }

    public void genererRapport() {
    }
}
