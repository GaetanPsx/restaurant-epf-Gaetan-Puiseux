package fr.epf.restaurant.model;

public class PlatIngredient {

    private Long ingredientId;
    private String nom;
    private String unite;
    private Double quantiteRequise;

    public PlatIngredient() {
    }

    public PlatIngredient(Long ingredientId, String nom, String unite, Double quantiteRequise) {
        this.ingredientId = ingredientId;
        this.nom = nom;
        this.unite = unite;
        this.quantiteRequise = quantiteRequise;
    }

    public Long getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(Long ingredientId) {
        this.ingredientId = ingredientId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    public Double getQuantiteRequise() {
        return quantiteRequise;
    }

    public void setQuantiteRequise(Double quantiteRequise) {
        this.quantiteRequise = quantiteRequise;
    }
}