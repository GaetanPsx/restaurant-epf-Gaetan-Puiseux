package fr.epf.restaurant.service.impl;

import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.dto.CommandeFournisseurDto;
import fr.epf.restaurant.service.CommandeFournisseurService;
import org.springframework.stereotype.Service;
import fr.epf.restaurant.dto.CreateCommandeFournisseurRequestDto;
import fr.epf.restaurant.dto.CreateLigneCommandeFournisseurRequestDto;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Service
public class CommandeFournisseurServiceImpl implements CommandeFournisseurService {

    private final CommandeFournisseurDao commandeFournisseurDao;

    public CommandeFournisseurServiceImpl(CommandeFournisseurDao commandeFournisseurDao) {
        this.commandeFournisseurDao = commandeFournisseurDao;
    }

    @Override
    public List<CommandeFournisseurDto> getAll() {
        return commandeFournisseurDao.findAll();
    }
    @Override
    public CommandeFournisseurDto getById(Long id) {
        return commandeFournisseurDao.findById(id);
    }
    @Override
    public CommandeFournisseurDto create(CreateCommandeFournisseurRequestDto request) {
        if (request.getFournisseurId() == null) return null;
        if (!commandeFournisseurDao.existsFournisseurById(request.getFournisseurId())) return null;
        if (request.getLignes() == null || request.getLignes().isEmpty()) return null;

        for (CreateLigneCommandeFournisseurRequestDto ligne : request.getLignes()) {
            if (ligne.getIngredientId() == null) return null;
            if (!commandeFournisseurDao.existsIngredientById(ligne.getIngredientId())) return null;
        }

        Long commandeId = commandeFournisseurDao.createCommande(request.getFournisseurId());

        for (CreateLigneCommandeFournisseurRequestDto ligne : request.getLignes()) {
            commandeFournisseurDao.createLigneCommande(
                    commandeId,
                    ligne.getIngredientId(),
                    ligne.getQuantite(),
                    ligne.getPrixUnitaire()
            );
        }

        return commandeFournisseurDao.findById(commandeId);
    }
    @Override
    public ResponseEntity<CommandeFournisseurDto> envoyer(Long id) {
        CommandeFournisseurDto commande = commandeFournisseurDao.findById(id);
        if (commande == null) return ResponseEntity.notFound().build();

        String statut = commandeFournisseurDao.findStatutById(id);
        if (!"EN_ATTENTE".equals(statut)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        commandeFournisseurDao.updateStatut(id, "ENVOYEE");
        return ResponseEntity.ok(commandeFournisseurDao.findById(id));
    }
    @Override
    public ResponseEntity<CommandeFournisseurDto> recevoir(Long id) {
        CommandeFournisseurDto commande = commandeFournisseurDao.findById(id);
        if (commande == null) return ResponseEntity.notFound().build();

        String statut = commandeFournisseurDao.findStatutById(id);
        if (!"ENVOYEE".equals(statut)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        commandeFournisseurDao.updateStatut(id, "RECUE");
        return ResponseEntity.ok(commandeFournisseurDao.findById(id));
    }

    @Override
    public ResponseEntity<Void> delete(Long id) {
        String statut = commandeFournisseurDao.findStatutById(id);
        if (statut == null) return ResponseEntity.notFound().build();
        commandeFournisseurDao.deleteCommande(id);
        return ResponseEntity.noContent().build();
    }
}
