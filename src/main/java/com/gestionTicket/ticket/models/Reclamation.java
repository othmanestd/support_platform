package com.gestionTicket.ticket.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Entity
public class Reclamation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String description;
    Date dateReception;
    String source;

    public Reclamation(int id, String description, String dateReception, String source) {
        this.id = id;
        this.description = description;
        try {
            this.dateReception = new SimpleDateFormat("yyyy-MM-dd").parse(dateReception);
        } catch (ParseException e) {
            this.dateReception = new Date();
        }
        this.source = source;
    }
    
    @Override
    public String toString() {
        return "Reclamation{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", dateReception=" + dateReception +
                ", source='" + source + '\'' +
                '}';
    }

    public Reclamation() {
        super();
    }

    public Reclamation(String description, Date dateReception, String source) {
        this.description = description;
        this.dateReception = dateReception;
        this.source = source;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDateReception() {
        return dateReception;
    }

    public void setDateReception(Date dateReception) {
        this.dateReception = dateReception;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    void envoyerAuSystemeIA(){

    }
}