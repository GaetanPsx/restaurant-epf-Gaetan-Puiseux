package fr.epf.restaurant.dto;

public class LigneCommandeFournisseurDto {

    private Long ingredientId;
    private Double quantiteCommandee;
    private Double prixUnitaire;

    public LigneCommandeFournisseurDto() {}

    public LigneCommandeFournisseurDto(Long ingredientId, Double quantiteCommandee, Double prixUnitaire) {
        this.ingredientId = ingredientId;
        this.quantiteCommandee = quantiteCommandee;
        this.prixUnitaire = prixUnitaire;
    }

    public Long getIngredientId() { return ingredientId; }
    public void setIngredientId(Long ingredientId) { this.ingredientId = ingredientId; }

    public Double getQuantiteCommandee() { return quantiteCommandee; }
    public void setQuantiteCommandee(Double quantiteCommandee) { this.quantiteCommandee = quantiteCommandee; }

    public Double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(Double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
}