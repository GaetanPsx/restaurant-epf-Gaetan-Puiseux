package fr.epf.restaurant.controller;

import fr.epf.restaurant.model.Plat;
import fr.epf.restaurant.service.PlatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PlatController {

    private final PlatService platService;

    public PlatController(PlatService platService) {
        this.platService = platService;
    }

    @GetMapping("/api/plats")
    public List<Plat> getAllPlats() {
        return platService.getAllPlats();
    }

    @GetMapping("/api/plats/{id}")
    public Plat getPlatById(@PathVariable Long id) {
        return platService.getPlatById(id);
    }
}