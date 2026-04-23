package fr.epf.restaurant.dao.impl;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dto.CommandeClientDetailDto;
import fr.epf.restaurant.dto.CommandeClientDto;
import fr.epf.restaurant.dto.LigneCommandeClientDto;
import fr.epf.restaurant.model.Client;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.List;

@Repository
public class CommandeClientDaoImpl implements CommandeClientDao {

    private final JdbcTemplate jdbcTemplate;

    public CommandeClientDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<CommandeClientDto> commandeMapper = (rs, rowNum) -> {
        Timestamp ts = rs.getTimestamp("date_commande");
        Client client = new Client(
                rs.getLong("client_id"),
                rs.getString("client_nom"),
                rs.getString("client_prenom"),
                rs.getString("client_email"),
                rs.getString("client_telephone")
        );
        return new CommandeClientDto(
                rs.getLong("id"),
                client,
                ts != null ? ts.toLocalDateTime().toString() : null,
                rs.getString("statut")
        );
    };

    @Override
    public List<CommandeClientDto> findAll() {
        String sql = """
                SELECT cc.id,
                       cc.date_commande,
                       cc.statut,
                       c.id AS client_id,
                       c.nom AS client_nom,
                       c.prenom AS client_prenom,
                       c.email AS client_email,
                       c.telephone AS client_telephone
                FROM COMMANDE_CLIENT cc
                JOIN CLIENT c ON cc.client_id = c.id
                ORDER BY cc.id
                """;
        List<CommandeClientDto> commandes = jdbcTemplate.query(sql, commandeMapper);
        for (CommandeClientDto commande : commandes) {
            commande.setLignes(findLignesByCommandeId(commande.getId()));
        }
        return commandes;
    }

    @Override
    public CommandeClientDetailDto findDetailById(Long id) {
        String sql = """
                SELECT cc.id,
                       cc.date_commande,
                       cc.statut,
                       c.id AS client_id,
                       c.nom AS client_nom,
                       c.prenom AS client_prenom,
                       c.email AS client_email,
                       c.telephone AS client_telephone
                FROM COMMANDE_CLIENT cc
                JOIN CLIENT c ON cc.client_id = c.id
                WHERE cc.id = ?
                """;
        List<CommandeClientDetailDto> results = jdbcTemplate.query(sql, (rs, rowNum) -> {
            Timestamp ts = rs.getTimestamp("date_commande");
            Client client = new Client(
                    rs.getLong("client_id"),
                    rs.getString("client_nom"),
                    rs.getString("client_prenom"),
                    rs.getString("client_email"),
                    rs.getString("client_telephone")
            );
            return new CommandeClientDetailDto(
                    rs.getLong("id"),
                    client,
                    ts != null ? ts.toLocalDateTime().toString() : null,
                    rs.getString("statut")
            );
        }, id);

        if (results.isEmpty()) return null;

        CommandeClientDetailDto commande = results.get(0);
        commande.setLignes(findLignesByCommandeId(id));
        return commande;
    }

    @Override
    public List<LigneCommandeClientDto> findLignesByCommandeId(Long commandeId) {
        String sql = """
                SELECT plat_id, quantite
                FROM LIGNE_COMMANDE_CLIENT
                WHERE commande_client_id = ?
                ORDER BY id
                """;
        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new LigneCommandeClientDto(
                        rs.getLong("plat_id"),
                        rs.getInt("quantite")
                ), commandeId);
    }

    @Override
    public Long createCommande(Long clientId) {
        String sql = """
                INSERT INTO COMMANDE_CLIENT (client_id, statut)
                VALUES (?, 'EN_ATTENTE')
                """;
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"ID"});
            ps.setLong(1, clientId);
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        if (key != null) return key.longValue();

        return jdbcTemplate.queryForObject("SELECT MAX(id) FROM COMMANDE_CLIENT", Long.class);
    }

    @Override
    public void createLigneCommande(Long commandeId, Long platId, Integer quantite) {
        String sql = """
                INSERT INTO LIGNE_COMMANDE_CLIENT (commande_client_id, plat_id, quantite)
                VALUES (?, ?, ?)
                """;
        jdbcTemplate.update(sql, commandeId, platId, quantite);
    }

    @Override
    public boolean existsClientById(Long clientId) {
        String sql = "SELECT COUNT(*) FROM CLIENT WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, clientId);
        return count != null && count > 0;
    }

    @Override
    public boolean existsPlatById(Long platId) {
        String sql = "SELECT COUNT(*) FROM PLAT WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, platId);
        return count != null && count > 0;
    }

    @Override
    public String findStatutById(Long commandeId) {
        String sql = "SELECT statut FROM COMMANDE_CLIENT WHERE id = ?";
        List<String> results = jdbcTemplate.query(sql,
                (rs, rowNum) -> rs.getString("statut"), commandeId);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public void updateStatut(Long commandeId, String statut) {
        String sql = "UPDATE COMMANDE_CLIENT SET statut = ? WHERE id = ?";
        jdbcTemplate.update(sql, statut, commandeId);
    }

    @Override
    public boolean hasStockSuffisant(Long commandeId) {
        String sql = """
                SELECT COUNT(*)
                FROM LIGNE_COMMANDE_CLIENT lcc
                JOIN PLAT_INGREDIENT pi ON lcc.plat_id = pi.plat_id
                JOIN INGREDIENT i ON pi.ingredient_id = i.id
                WHERE lcc.commande_client_id = ?
                  AND i.stock_actuel < pi.quantite_requise * lcc.quantite
                """;
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, commandeId);
        return count != null && count == 0;
    }

    @Override
    public void decrementerStock(Long commandeId) {
        String sql = """
                UPDATE INGREDIENT i
                SET i.stock_actuel = i.stock_actuel - (
                    SELECT SUM(pi.quantite_requise * lcc.quantite)
                    FROM LIGNE_COMMANDE_CLIENT lcc
                    JOIN PLAT_INGREDIENT pi ON lcc.plat_id = pi.plat_id
                    WHERE lcc.commande_client_id = ?
                      AND pi.ingredient_id = i.id
                )
                WHERE i.id IN (
                    SELECT DISTINCT pi2.ingredient_id
                    FROM LIGNE_COMMANDE_CLIENT lcc2
                    JOIN PLAT_INGREDIENT pi2 ON lcc2.plat_id = pi2.plat_id
                    WHERE lcc2.commande_client_id = ?
                )
                """;
        jdbcTemplate.update(sql, commandeId, commandeId);
    }

    @Override
    public void deleteCommande(Long id) {
        // Supprimer les lignes d'abord (contrainte FK)
        jdbcTemplate.update(
                "DELETE FROM LIGNE_COMMANDE_CLIENT WHERE commande_client_id = ?", id);
        jdbcTemplate.update(
                "DELETE FROM COMMANDE_CLIENT WHERE id = ?", id);
    }
}