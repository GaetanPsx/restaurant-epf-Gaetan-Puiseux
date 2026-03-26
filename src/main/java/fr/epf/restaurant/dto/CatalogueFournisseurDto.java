package fr.epf.restaurant.dto;

public class CatalogueFournisseurDto {

    private Long ingredientId;
    private String ingredientNom;
    private String ingredientUnite;
    private Double prixUnitaire;

    public CatalogueFournisseurDto() {
    }

    public CatalogueFournisseurDto(
            Long ingredientId, String ingredientNom, String ingredientUnite, Double prixUnitaire) {
        this.ingredientId = ingredientId;
        this.ingredientNom = ingredientNom;
        this.ingredientUnite = ingredientUnite;
        this.prixUnitaire = prixUnitaire;
    }

    public Long getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(Long ingredientId) {
        this.ingredientId = ingredientId;
    }

    public String getIngredientNom() {
        return ingredientNom;
    }

    public void setIngredientNom(String ingredientNom) {
        this.ingredientNom = ingredientNom;
    }

    public String getIngredientUnite() {
        return ingredientUnite;
    }

    public void setIngredientUnite(String ingredientUnite) {
        this.ingredientUnite = ingredientUnite;
    }

    public Double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(Double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }
}