package fr.epf.restaurant.dto;

import fr.epf.restaurant.model.Client;

import java.util.List;

public class CommandeClientDetailDto {

    private Long id;
    private Client client;
    private String dateCommande;
    private String statut;
    private List<LigneCommandeClientDto> lignes;

    public CommandeClientDetailDto() {
    }

    public CommandeClientDetailDto(Long id, Client client, String dateCommande, String statut) {
        this.id = id;
        this.client = client;
        this.dateCommande = dateCommande;
        this.statut = statut;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(String dateCommande) {
        this.dateCommande = dateCommande;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public List<LigneCommandeClientDto> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommandeClientDto> lignes) {
        this.lignes = lignes;
    }
}