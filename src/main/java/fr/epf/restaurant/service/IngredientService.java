package fr.epf.restaurant.service;

import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.model.Ingredient;
import org.springframework.stereotype.Service;
import fr.epf.restaurant.dto.PrixIngredientDto;
import fr.epf.restaurant.dto.RecommandationDto;
import java.util.List;

@Service
public class IngredientService {

    private final IngredientDao ingredientDao;

    public IngredientService(IngredientDao ingredientDao) {
        this.ingredientDao = ingredientDao;
    }

    public List<Ingredient> getAllIngredients() {
        return ingredientDao.findAll();
    }
    public List<Ingredient> getIngredientsEnAlerte() {
        return ingredientDao.findAlertes();
    }
    public List<PrixIngredientDto> getPrixIngredient(Long id) {
        return ingredientDao.findPrixByIngredientId(id);
    }
    public RecommandationDto getRecommandation(Long id) {
        return ingredientDao.findBestFournisseur(id);
    }
}