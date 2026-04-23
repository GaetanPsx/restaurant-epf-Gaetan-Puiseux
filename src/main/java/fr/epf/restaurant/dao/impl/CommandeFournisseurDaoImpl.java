package fr.epf.restaurant.dao.impl;

import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.dto.CommandeFournisseurDto;
import fr.epf.restaurant.dto.LigneCommandeFournisseurDto;
import fr.epf.restaurant.model.Fournisseur;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.List;

@Repository
public class CommandeFournisseurDaoImpl implements CommandeFournisseurDao {

    private final JdbcTemplate jdbcTemplate;

    public CommandeFournisseurDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<CommandeFournisseurDto> findAll() {
        String sql = """
                SELECT cf.id,
                       cf.date_commande,
                       cf.statut,
                       f.id AS fournisseur_id,
                       f.nom AS fournisseur_nom,
                       f.contact AS fournisseur_contact,
                       f.email AS fournisseur_email
                FROM COMMANDE_FOURNISSEUR cf
                JOIN FOURNISSEUR f ON cf.fournisseur_id = f.id
                ORDER BY cf.id
                """;

        List<CommandeFournisseurDto> commandes = jdbcTemplate.query(sql, (rs, rowNum) -> {
            Timestamp ts = rs.getTimestamp("date_commande");
            Fournisseur fournisseur = new Fournisseur(
                    rs.getLong("fournisseur_id"),
                    rs.getString("fournisseur_nom"),
                    rs.getString("fournisseur_contact"),
                    rs.getString("fournisseur_email")
            );
            return new CommandeFournisseurDto(
                    rs.getLong("id"),
                    fournisseur,
                    ts != null ? ts.toLocalDateTime().toString() : null,
                    rs.getString("statut")
            );
        });

        for (CommandeFournisseurDto commande : commandes) {
            commande.setLignes(findLignesByCommandeId(commande.getId()));
        }

        return commandes;
    }

    @Override
    public List<LigneCommandeFournisseurDto> findLignesByCommandeId(Long commandeId) {
        String sql = """
                SELECT ingredient_id, quantite_commandee, prix_unitaire
                FROM LIGNE_COMMANDE_FOURNISSEUR
                WHERE commande_fournisseur_id = ?
                ORDER BY id
                """;
        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new LigneCommandeFournisseurDto(
                        rs.getLong("ingredient_id"),
                        rs.getDouble("quantite_commandee"),
                        rs.getDouble("prix_unitaire")
                ), commandeId);
    }
    @Override
    public CommandeFournisseurDto findById(Long id) {
        String sql = """
            SELECT cf.id,
                   cf.date_commande,
                   cf.statut,
                   f.id AS fournisseur_id,
                   f.nom AS fournisseur_nom,
                   f.contact AS fournisseur_contact,
                   f.email AS fournisseur_email
            FROM COMMANDE_FOURNISSEUR cf
            JOIN FOURNISSEUR f ON cf.fournisseur_id = f.id
            WHERE cf.id = ?
            """;

        List<CommandeFournisseurDto> results = jdbcTemplate.query(sql, (rs, rowNum) -> {
            Timestamp ts = rs.getTimestamp("date_commande");
            Fournisseur fournisseur = new Fournisseur(
                    rs.getLong("fournisseur_id"),
                    rs.getString("fournisseur_nom"),
                    rs.getString("fournisseur_contact"),
                    rs.getString("fournisseur_email")
            );
            return new CommandeFournisseurDto(
                    rs.getLong("id"),
                    fournisseur,
                    ts != null ? ts.toLocalDateTime().toString() : null,
                    rs.getString("statut")
            );
        }, id);

        if (results.isEmpty()) return null;

        CommandeFournisseurDto commande = results.get(0);
        commande.setLignes(findLignesByCommandeId(id));
        return commande;
    }
    @Override
    public boolean existsFournisseurById(Long fournisseurId) {
        String sql = "SELECT COUNT(*) FROM FOURNISSEUR WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, fournisseurId);
        return count != null && count > 0;
    }

    @Override
    public boolean existsIngredientById(Long ingredientId) {
        String sql = "SELECT COUNT(*) FROM INGREDIENT WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, ingredientId);
        return count != null && count > 0;
    }

    @Override
    public Long createCommande(Long fournisseurId) {
        String sql = """
            INSERT INTO COMMANDE_FOURNISSEUR (fournisseur_id, statut)
            VALUES (?, 'EN_ATTENTE')
            """;
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"ID"});
            ps.setLong(1, fournisseurId);
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        if (key != null) return key.longValue();

        return jdbcTemplate.queryForObject("SELECT MAX(id) FROM COMMANDE_FOURNISSEUR", Long.class);
    }

    @Override
    public void createLigneCommande(Long commandeId, Long ingredientId, Double quantite, Double prixUnitaire) {
        String sql = """
            INSERT INTO LIGNE_COMMANDE_FOURNISSEUR
                (commande_fournisseur_id, ingredient_id, quantite_commandee, prix_unitaire)
            VALUES (?, ?, ?, ?)
            """;
        jdbcTemplate.update(sql, commandeId, ingredientId, quantite, prixUnitaire);
    }
    @Override
    public String findStatutById(Long id) {
        String sql = "SELECT statut FROM COMMANDE_FOURNISSEUR WHERE id = ?";
        List<String> results = jdbcTemplate.query(sql,
                (rs, rowNum) -> rs.getString("statut"), id);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public void updateStatut(Long id, String statut) {
        String sql = "UPDATE COMMANDE_FOURNISSEUR SET statut = ? WHERE id = ?";
        jdbcTemplate.update(sql, statut, id);
    }
    @Override
    public void deleteCommande(Long id) {
        jdbcTemplate.update(
                "DELETE FROM LIGNE_COMMANDE_FOURNISSEUR WHERE commande_fournisseur_id = ?", id);
        jdbcTemplate.update(
                "DELETE FROM COMMANDE_FOURNISSEUR WHERE id = ?", id);
    }
}