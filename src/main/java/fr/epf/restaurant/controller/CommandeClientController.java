package fr.epf.restaurant.controller;

import fr.epf.restaurant.dto.CommandeClientDetailDto;
import fr.epf.restaurant.dto.CommandeClientDto;
import fr.epf.restaurant.service.CommandeClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

        if (commande == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(commande);
    }
}