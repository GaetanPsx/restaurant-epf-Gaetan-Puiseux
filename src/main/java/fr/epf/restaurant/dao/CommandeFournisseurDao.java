package fr.epf.restaurant.dao;

import fr.epf.restaurant.dto.CommandeFournisseurDto;
import fr.epf.restaurant.dto.LigneCommandeFournisseurDto;
import java.util.List;

public interface CommandeFournisseurDao {

    List<CommandeFournisseurDto> findAll();
    List<LigneCommandeFournisseurDto> findLignesByCommandeId(Long commandeId);
    CommandeFournisseurDto findById(Long id);
    boolean existsFournisseurById(Long fournisseurId);
    boolean existsIngredientById(Long ingredientId);
    Long createCommande(Long fournisseurId);
    void createLigneCommande(Long commandeId, Long ingredientId, Double quantite, Double prixUnitaire);
    String findStatutById(Long id);
    void updateStatut(Long id, String statut);
    void deleteCommande(Long id);

}
