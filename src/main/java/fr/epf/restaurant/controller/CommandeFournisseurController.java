package fr.epf.restaurant.controller;

import fr.epf.restaurant.dto.CommandeFournisseurDto;
import fr.epf.restaurant.service.CommandeFournisseurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
import fr.epf.restaurant.dto.CreateCommandeFournisseurRequestDto;
@RestController
@RequestMapping("/api/commandes/fournisseur")
public class CommandeFournisseurController {

    private final CommandeFournisseurService commandeFournisseurService;

    public CommandeFournisseurController(CommandeFournisseurService commandeFournisseurService) {
        this.commandeFournisseurService = commandeFournisseurService;
    }

    @GetMapping
    public ResponseEntity<List<CommandeFournisseurDto>> getAll() {
        return ResponseEntity.ok(commandeFournisseurService.getAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<CommandeFournisseurDto> getById(@PathVariable Long id) {
        CommandeFournisseurDto commande = commandeFournisseurService.getById(id);
        if (commande == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(commande);
    }

    @PostMapping
    public ResponseEntity<CommandeFournisseurDto> create(
            @RequestBody CreateCommandeFournisseurRequestDto request) {
        CommandeFournisseurDto created = commandeFournisseurService.create(request);
        if (created == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    @PutMapping("/{id}/envoyer")
    public ResponseEntity<CommandeFournisseurDto> envoyer(@PathVariable Long id) {
        return commandeFournisseurService.envoyer(id);
    }
    @PutMapping("/{id}/recevoir")
    public ResponseEntity<CommandeFournisseurDto> recevoir(@PathVariable Long id) {
        return commandeFournisseurService.recevoir(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return commandeFournisseurService.delete(id);
    }
}