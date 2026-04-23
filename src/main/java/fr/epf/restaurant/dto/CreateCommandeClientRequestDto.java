package fr.epf.restaurant.dto;

import java.util.List;

public class CreateCommandeClientRequestDto {

    private Long clientId;
    private List<CreateLigneCommandeClientRequestDto> lignes;

    public CreateCommandeClientRequestDto() {
    }

    public CreateCommandeClientRequestDto(Long clientId, List<CreateLigneCommandeClientRequestDto> lignes) {
        this.clientId = clientId;
        this.lignes = lignes;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public List<CreateLigneCommandeClientRequestDto> getLignes() {
        return lignes;
    }

    public void setLignes(List<CreateLigneCommandeClientRequestDto> lignes) {
        this.lignes = lignes;
    }
}