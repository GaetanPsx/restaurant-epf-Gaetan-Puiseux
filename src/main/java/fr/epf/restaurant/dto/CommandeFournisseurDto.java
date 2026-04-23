package fr.epf.restaurant.dto;

import fr.epf.restaurant.model.Fournisseur;
import java.util.List;

public class CommandeFournisseurDto {

    private Long id;
    private Fournisseur fournisseur;
    private String dateCommande;
    private String statut;
    private List<LigneCommandeFournisseurDto> lignes;

    public CommandeFournisseurDto() {}

    public CommandeFournisseurDto(Long id, Fournisseur fournisseur, String dateCommande, String statut) {
        this.id = id;
        this.fournisseur = fournisseur;
        this.dateCommande = dateCommande;
        this.statut = statut;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Fournisseur getFournisseur() { return fournisseur; }
    public void setFournisseur(Fournisseur fournisseur) { this.fournisseur = fournisseur; }

    public String getDateCommande() { return dateCommande; }
    public void setDateCommande(String dateCommande) { this.dateCommande = dateCommande; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public List<LigneCommandeFournisseurDto> getLignes() { return lignes; }
    public void setLignes(List<LigneCommandeFournisseurDto> lignes) { this.lignes = lignes; }
}