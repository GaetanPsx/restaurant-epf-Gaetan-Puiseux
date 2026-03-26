package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Fournisseur;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import fr.epf.restaurant.dto.CatalogueFournisseurDto;
import java.util.List;

@Repository
public class FournisseurDao {

    private final JdbcTemplate jdbcTemplate;

    public FournisseurDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Fournisseur> findAll() {
        String sql = "SELECT id, nom, contact, email FROM FOURNISSEUR";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Fournisseur(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("contact"),
                        rs.getString("email")
                )
        );
    }
    public List<CatalogueFournisseurDto> findCatalogueByFournisseurId(Long fournisseurId) {
        String sql = """
            SELECT i.id, i.nom, i.unite, fi.prix_unitaire
            FROM FOURNISSEUR_INGREDIENT fi
            JOIN INGREDIENT i ON i.id = fi.ingredient_id
            WHERE fi.fournisseur_id = ?
            ORDER BY i.nom ASC
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new CatalogueFournisseurDto(
                        rs.getLong("id"),
                        rs.getString("nom"),
                        rs.getString("unite"),
                        rs.getDouble("prix_unitaire")
                ), fournisseurId
        );
    }
}