package fr.epf.restaurant.dto;

public class RecommandationDto {

    private Long fournisseurId;
    private String fournisseurNom;
    private Double prixUnitaire;
    private Double quantiteRecommandee;

    public RecommandationDto() {
    }

    public RecommandationDto(
            Long fournisseurId, String fournisseurNom, Double prixUnitaire, Double quantiteRecommandee) {
        this.fournisseurId = fournisseurId;
        this.fournisseurNom = fournisseurNom;
        this.prixUnitaire = prixUnitaire;
        this.quantiteRecommandee = quantiteRecommandee;
    }

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public String getFournisseurNom() {
        return fournisseurNom;
    }

    public Double getPrixUnitaire() {
        return prixUnitaire;
    }

    public Double getQuantiteRecommandee() {
        return quantiteRecommandee;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public void setFournisseurNom(String fournisseurNom) {
        this.fournisseurNom = fournisseurNom;
    }

    public void setPrixUnitaire(Double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public void setQuantiteRecommandee(Double quantiteRecommandee) {
        this.quantiteRecommandee = quantiteRecommandee;
    }
}