package fr.epf.restaurant.dto;

public class CreateLigneCommandeClientRequestDto {

    private Long platId;
    private Integer quantite;

    public CreateLigneCommandeClientRequestDto() {
    }

    public CreateLigneCommandeClientRequestDto(Long platId, Integer quantite) {
        this.platId = platId;
        this.quantite = quantite;
    }

    public Long getPlatId() {
        return platId;
    }

    public void setPlatId(Long platId) {
        this.platId = platId;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }
}