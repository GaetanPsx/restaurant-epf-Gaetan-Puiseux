package fr.epf.restaurant.controller;

import fr.epf.restaurant.model.Fournisseur;
import fr.epf.restaurant.service.FournisseurService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import fr.epf.restaurant.dto.CatalogueFournisseurDto;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@RestController
public class FournisseurController {

    private final FournisseurService fournisseurService;

    public FournisseurController(FournisseurService fournisseurService) {
        this.fournisseurService = fournisseurService;
    }

    @GetMapping("/api/fournisseurs")
    public List<Fournisseur> getAllFournisseurs() {
        return fournisseurService.getAllFournisseurs();
    }
    @GetMapping("/api/fournisseurs/{id}/catalogue")
    public List<CatalogueFournisseurDto> getCatalogueByFournisseurId(@PathVariable Long id) {
        return fournisseurService.getCatalogueByFournisseurId(id);
    }
}