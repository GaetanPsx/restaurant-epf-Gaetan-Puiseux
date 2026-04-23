package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Ingredient;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import fr.epf.restaurant.dto.PrixIngredientDto;
import fr.epf.restaurant.dto.RecommandationDto;
import java.util.List;

@Repository
public class IngredientDao {

    private final JdbcTemplate jdbcTemplate;

    public IngredientDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Ingredient> findAll() {
        String sql = "SELECT id, nom, unite, stock_actuel, seuil_alerte FROM INGREDIENT";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Ingredient(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getDouble("stock_actuel"),
                        rs.getString("unite"),
                        rs.getDouble("seuil_alerte")
                )
        );

    }
    public List<Ingredient> findAlertes() {
        String sql = """
            SELECT id, nom, unite, stock_actuel, seuil_alerte
            FROM INGREDIENT
            WHERE stock_actuel < seuil_alerte
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Ingredient(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getDouble("stock_actuel"),
                        rs.getString("unite"),
                        rs.getDouble("seuil_alerte")
                )
        );
    }
    public List<PrixIngredientDto> findPrixByIngredientId(Long ingredientId) {
        String sql = """
            SELECT f.id, f.nom, fi.prix_unitaire
            FROM FOURNISSEUR_INGREDIENT fi
            JOIN FOURNISSEUR f ON f.id = fi.fournisseur_id
            WHERE fi.ingredient_id = ?
            ORDER BY fi.prix_unitaire ASC
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new PrixIngredientDto(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getDouble("prix_unitaire")
                ), ingredientId
        );
    }
    public RecommandationDto findBestFournisseur(Long ingredientId) {
        String sql = """
            SELECT f.id, f.nom, fi.prix_unitaire,
                   (i.seuil_alerte - i.stock_actuel) AS quantite_recommandee
            FROM FOURNISSEUR_INGREDIENT fi
            JOIN FOURNISSEUR f ON f.id = fi.fournisseur_id
            JOIN INGREDIENT i ON i.id = fi.ingredient_id
            WHERE fi.ingredient_id = ?
            ORDER BY fi.prix_unitaire ASC
            LIMIT 1
            """;

        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) ->
                    new RecommandationDto(
                            rs.getLong("id"),
                            rs.getString("nom"),
                            rs.getDouble("prix_unitaire"),
                            rs.getDouble("quantite_recommandee")
                    ), ingredientId
            );
        } catch (Exception e) {
            return null;
        }
    }
    public List<Ingredient> findAlertesAfterCommande(Long commandeId) {
        String sql = """
        SELECT DISTINCT i.id, i.nom, i.unite, i.stock_actuel, i.seuil_alerte
        FROM INGREDIENT i
        JOIN PLAT_INGREDIENT pi ON pi.ingredient_id = i.id
        JOIN LIGNE_COMMANDE_CLIENT lcc ON lcc.plat_id = pi.plat_id
        WHERE lcc.commande_client_id = ?
          AND i.stock_actuel < i.seuil_alerte
        """;
        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Ingredient(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getDouble("stock_actuel"),
                        rs.getString("unite"),
                        rs.getDouble("seuil_alerte")
                ), commandeId
        );
    }

}