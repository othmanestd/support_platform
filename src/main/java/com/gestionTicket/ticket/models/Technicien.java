package com.gestionTicket.ticket.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Technicien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String nom;
    String specialite;
    int niveauExperience;

    @Override
    public String toString() {
        return "Technicien{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", specialite='" + specialite + '\'' +
                ", niveauExperience=" + niveauExperience +
                '}';
    }

    public Technicien() {
        super();
    }

    public Technicien(String nom, String specialite, int niveauExperience) {
        this.nom = nom;
        this.specialite = specialite;
        this.niveauExperience = niveauExperience;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public int getNiveauExperience() {
        return niveauExperience;
    }

    public void setNiveauExperience(int niveauExperience) {
        this.niveauExperience = niveauExperience;
    }

    void prendreEnCharge() {

    }

    void resoudreTicket() {

    }
}
