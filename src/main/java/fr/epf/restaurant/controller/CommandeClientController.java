package fr.epf.restaurant.controller;

import fr.epf.restaurant.dto.*;
import fr.epf.restaurant.service.CommandeClientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commandes/client")
public class CommandeClientController {

    private final CommandeClientService commandeClientService;

    public CommandeClientController(CommandeClientService commandeClientService) {
        this.commandeClientService = commandeClientService;
    }

    @GetMapping
    public ResponseEntity<List<CommandeClientDto>> getAll() {
        return ResponseEntity.ok(commandeClientService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommandeClientDetailDto> getById(@PathVariable Long id) {
        CommandeClientDetailDto commande = commandeClientService.getDetailById(id);
        if (commande == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(commande);
    }

    @PostMapping
    public ResponseEntity<CommandeClientDto> create(
            @RequestBody CreateCommandeClientRequestDto request) {
        CommandeClientDto created = commandeClientService.create(request);
        if (created == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}/preparer")
    public ResponseEntity<PreparerCommandeResponseDto> preparer(@PathVariable Long id) {
        return commandeClientService.preparer(id);
    }

    @PutMapping("/{id}/servir")
    public ResponseEntity<CommandeClientDto> servir(@PathVariable Long id) {
        return commandeClientService.servir(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return commandeClientService.delete(id);
    }
}