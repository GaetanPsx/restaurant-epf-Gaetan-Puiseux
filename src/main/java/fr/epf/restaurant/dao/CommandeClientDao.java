package fr.epf.restaurant.dao;

import fr.epf.restaurant.dto.CommandeClientDetailDto;
import fr.epf.restaurant.dto.CommandeClientDto;
import fr.epf.restaurant.dto.LigneCommandeClientDto;

import java.util.List;

public interface CommandeClientDao {

    List<CommandeClientDto> findAll();

    CommandeClientDetailDto findDetailById(Long id);

    List<LigneCommandeClientDto> findLignesByCommandeId(Long commandeId);
}