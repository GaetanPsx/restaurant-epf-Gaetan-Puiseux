package fr.epf.restaurant.service.impl;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.dto.*;
import fr.epf.restaurant.service.CommandeClientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import fr.epf.restaurant.dto.PreparerCommandeResponseDto;
import fr.epf.restaurant.model.Ingredient;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@Service
public class CommandeClientServiceImpl implements CommandeClientService {

    private final CommandeClientDao commandeClientDao;
    private final IngredientDao ingredientDao;

    public CommandeClientServiceImpl(CommandeClientDao commandeClientDao,
                                     IngredientDao ingredientDao) {
        this.commandeClientDao = commandeClientDao;
        this.ingredientDao = ingredientDao;
    }

    @Override
    public List<CommandeClientDto> getAll() {
        return commandeClientDao.findAll();
    }

    @Override
    public CommandeClientDetailDto getDetailById(Long id) {
        return commandeClientDao.findDetailById(id);
    }

    @Override
    public CommandeClientDto create(CreateCommandeClientRequestDto request) {
        if (request.getClientId() == null) return null;
        if (!commandeClientDao.existsClientById(request.getClientId())) return null;
        if (request.getLignes() == null || request.getLignes().isEmpty()) return null;

        for (CreateLigneCommandeClientRequestDto ligne : request.getLignes()) {
            if (ligne.getPlatId() == null || ligne.getQuantite() == null) return null;
            if (!commandeClientDao.existsPlatById(ligne.getPlatId())) return null;
        }

        Long commandeId = commandeClientDao.createCommande(request.getClientId());

        for (CreateLigneCommandeClientRequestDto ligne : request.getLignes()) {
            commandeClientDao.createLigneCommande(commandeId, ligne.getPlatId(), ligne.getQuantite());
        }

        return commandeClientDao.findAll()
                .stream()
                .filter(c -> c.getId().equals(commandeId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public ResponseEntity<PreparerCommandeResponseDto> preparer(Long id) {
        // 404 si commande inexistante
        CommandeClientDto commande = commandeClientDao.findAll()
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (commande == null) {
            return ResponseEntity.notFound().build();
        }

        // 409 si pas EN_ATTENTE
        String statut = commandeClientDao.findStatutById(id);
        if (!"EN_ATTENTE".equals(statut)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // 422 si stock insuffisant
        if (!commandeClientDao.hasStockSuffisant(id)) {
            return ResponseEntity.unprocessableEntity().build();
        }

        // Décrémente stock + change statut
        commandeClientDao.decrementerStock(id);
        commandeClientDao.updateStatut(id, "EN_PREPARATION");

        // Recharge la commande mise à jour
        CommandeClientDto updated = commandeClientDao.findAll()
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        // Récupère les alertes après décrémentation
        List<fr.epf.restaurant.model.Ingredient> alertes =
                ingredientDao.findAlertesAfterCommande(id);

        return ResponseEntity.ok(new PreparerCommandeResponseDto(updated, alertes));
    }
    @Override
    public ResponseEntity<CommandeClientDto> servir(Long id) {
        CommandeClientDto commande = commandeClientDao.findAll()
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (commande == null) {
            return ResponseEntity.notFound().build();
        }

        String statut = commandeClientDao.findStatutById(id);
        if (!"EN_PREPARATION".equals(statut)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        commandeClientDao.updateStatut(id, "SERVIE");

        CommandeClientDto updated = commandeClientDao.findAll()
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        return ResponseEntity.ok(updated);
    }
    @Override
    public ResponseEntity<Void> delete(Long id) {
        String statut = commandeClientDao.findStatutById(id);
        if (statut == null) {
            return ResponseEntity.notFound().build();
        }
        commandeClientDao.deleteCommande(id);
        return ResponseEntity.noContent().build();
    }
}