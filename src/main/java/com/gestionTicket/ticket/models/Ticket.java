package com.gestionTicket.ticket.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTicket;

    private String description;
    private String priorite;
    private String statut;
    private LocalDate dateCreation;
    private String feedback;

    // Constructors
    public Ticket() {
        super();
        this.dateCreation = LocalDate.now();
    }

    public Ticket(String description, String priorite, String statut) {
        this.description = description;
        this.priorite = priorite;
        this.statut = statut;
        this.dateCreation = LocalDate.now();
    }

    public Ticket(String description, String priorite, String statut, String feedback) {
        this.description = description;
        this.priorite = priorite;
        this.statut = statut;
        this.feedback = feedback;
        this.dateCreation = LocalDate.now();
    }

    // Getters and Setters
    public Long getIdTicket() {
        return idTicket;
    }

    public void setIdTicket(Long idTicket) {
        this.idTicket = idTicket;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriorite() {
        return priorite;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "idTicket=" + idTicket +
                ", description='" + description + '\'' +
                ", priorite='" + priorite + '\'' +
                ", statut='" + statut + '\'' +
                ", dateCreation=" + dateCreation +
                ", feedback='" + feedback + '\'' +
                '}';
    }
}