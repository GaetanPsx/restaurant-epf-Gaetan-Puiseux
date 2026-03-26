package fr.epf.restaurant.controller;

import fr.epf.restaurant.model.Client;
import fr.epf.restaurant.service.ClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/api/clients")
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }
}