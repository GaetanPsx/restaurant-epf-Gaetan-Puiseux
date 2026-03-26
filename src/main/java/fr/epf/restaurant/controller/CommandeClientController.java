package fr.epf.restaurant.controller;

import fr.epf.restaurant.dto.CommandeClientDto;
import fr.epf.restaurant.service.CommandeClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequestMapping("/api/commandes/client")
public class CommandeClientController {

    private final CommandeClientService commandeClientService;

    public CommandeClientController(CommandeClientService commandeClientService) {
        this.commandeClientService = commandeClientService;
    }

    @GetMapping
    public List<CommandeClientDto> getAll() {
        return commandeClientService.getAll();
    }
}