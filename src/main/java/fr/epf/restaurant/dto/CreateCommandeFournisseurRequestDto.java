package fr.epf.restaurant.dto;

import java.util.List;

public class CreateCommandeFournisseurRequestDto {

    private Long fournisseurId;
    private List<CreateLigneCommandeFournisseurRequestDto> lignes;

    public CreateCommandeFournisseurRequestDto() {}

    public Long getFournisseurId() { return fournisseurId; }
    public void setFournisseurId(Long fournisseurId) { this.fournisseurId = fournisseurId; }

    public List<CreateLigneCommandeFournisseurRequestDto> getLignes() { return lignes; }
    public void setLignes(List<CreateLigneCommandeFournisseurRequestDto> lignes) { this.lignes = lignes; }
}