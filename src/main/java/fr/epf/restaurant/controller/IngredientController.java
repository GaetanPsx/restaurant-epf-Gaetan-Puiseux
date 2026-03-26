package fr.epf.restaurant.controller;

import fr.epf.restaurant.model.Ingredient;
import fr.epf.restaurant.service.IngredientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import fr.epf.restaurant.dto.PrixIngredientDto;
import fr.epf.restaurant.dto.RecommandationDto;
import java.util.List;

@RestController
public class IngredientController {

    private final IngredientService ingredientService;

    public IngredientController(IngredientService ingredientService) {
        this.ingredientService = ingredientService;
    }

    @GetMapping("/api/ingredients")
    public List<Ingredient> getAllIngredients() {
        return ingredientService.getAllIngredients();
    }
    @GetMapping("/api/ingredients/alertes")
    public List<Ingredient> getIngredientsEnAlerte() {
        return ingredientService.getIngredientsEnAlerte();
    }
    @GetMapping("/api/ingredients/{id}/prix")
    public List<PrixIngredientDto> getPrixIngredient(@PathVariable Long id) {
        return ingredientService.getPrixIngredient(id);
    }
    @GetMapping("/api/ingredients/{id}/recommandation")
    public RecommandationDto getRecommandation(@PathVariable Long id) {
        return ingredientService.getRecommandation(id);
    }
}