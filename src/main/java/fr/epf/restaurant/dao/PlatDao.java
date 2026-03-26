package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Plat;
import fr.epf.restaurant.model.PlatIngredient;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PlatDao {

    private final JdbcTemplate jdbcTemplate;

    public PlatDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Plat> findAll() {
        String sql = "SELECT id, nom, description, prix FROM PLAT";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Plat(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getDouble("prix")
                )
        );
    }

    public Plat findById(Long id) {
        String sql = "SELECT id, nom, description, prix FROM PLAT WHERE id = ?";

        Plat plat = jdbcTemplate.queryForObject(sql, (rs, rowNum) ->
                new Plat(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getDouble("prix")
                ), id
        );

        if (plat != null) {
            plat.setIngredients(findIngredientsByPlatId(id));
        }

        return plat;
    }

    public List<PlatIngredient> findIngredientsByPlatId(Long platId) {
        String sql = """
            SELECT i.id, i.nom, i.unite, pi.quantite_requise
            FROM PLAT_INGREDIENT pi
            JOIN INGREDIENT i ON i.id = pi.ingredient_id
            WHERE pi.plat_id = ?
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new PlatIngredient(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("unite"),
                        rs.getDouble("quantite_requise")
                ), platId
        );
    }
}