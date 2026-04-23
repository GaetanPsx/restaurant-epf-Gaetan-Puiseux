package fr.epf.restaurant.dto;

import fr.epf.restaurant.model.Ingredient;
import java.util.List;

public class PreparerCommandeResponseDto {

    private CommandeClientDto commande;
    private List<Ingredient> alertes;

    public PreparerCommandeResponseDto() {}

    public PreparerCommandeResponseDto(CommandeClientDto commande, List<Ingredient> alertes) {
        this.commande = commande;
        this.alertes = alertes;
    }

    public CommandeClientDto getCommande() { return commande; }
    public void setCommande(CommandeClientDto commande) { this.commande = commande; }

    public List<Ingredient> getAlertes() { return alertes; }
    public void setAlertes(List<Ingredient> alertes) { this.alertes = alertes; }
}