package fr.epf.restaurant.dto;

public class CreateLigneCommandeFournisseurRequestDto {

    private Long ingredientId;
    private Double quantite;
    private Double prixUnitaire;

    public CreateLigneCommandeFournisseurRequestDto() {}

    public Long getIngredientId() { return ingredientId; }
    public void setIngredientId(Long ingredientId) { this.ingredientId = ingredientId; }

    public Double getQuantite() { return quantite; }
    public void setQuantite(Double quantite) { this.quantite = quantite; }

    public Double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(Double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
}