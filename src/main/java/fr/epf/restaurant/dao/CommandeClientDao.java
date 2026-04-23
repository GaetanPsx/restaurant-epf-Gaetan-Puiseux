package fr.epf.restaurant.dao;

import fr.epf.restaurant.dto.CommandeClientDetailDto;
import fr.epf.restaurant.dto.CommandeClientDto;
import fr.epf.restaurant.dto.LigneCommandeClientDto;

import java.util.List;

public interface CommandeClientDao {

    List<CommandeClientDto> findAll();

    CommandeClientDetailDto findDetailById(Long id);

    List<LigneCommandeClientDto> findLignesByCommandeId(Long commandeId);

    Long createCommande(Long clientId);

    void createLigneCommande(Long commandeId, Long platId, Integer quantite);

    boolean existsClientById(Long clientId);

    boolean existsPlatById(Long platId);

    String findStatutById(Long commandeId);

    void updateStatut(Long commandeId, String statut);

    boolean hasStockSuffisant(Long commandeId);

    void decrementerStock(Long commandeId);

    void deleteCommande(Long id);

}