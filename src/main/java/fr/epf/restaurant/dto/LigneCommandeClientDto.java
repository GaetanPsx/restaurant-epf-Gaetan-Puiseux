package fr.epf.restaurant.dto;

public class LigneCommandeClientDto {

    private Long platId;
    private Integer quantite;

    public LigneCommandeClientDto() {
    }

    public LigneCommandeClientDto(Long platId, Integer quantite) {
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