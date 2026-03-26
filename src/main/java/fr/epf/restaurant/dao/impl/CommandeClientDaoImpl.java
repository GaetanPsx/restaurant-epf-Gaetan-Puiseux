package fr.epf.restaurant.dao.impl;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dto.CommandeClientDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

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
        return new CommandeClientDto(
                rs.getLong("id"),
                rs.getLong("client_id"),
                ts != null ? ts.toLocalDateTime().toString() : null,
                rs.getString("statut")
        );
    };

    @Override
    public List<CommandeClientDto> findAll() {
        String sql = """
                SELECT id, client_id, date_commande, statut
                FROM COMMANDE_CLIENT
                ORDER BY id
                """;
        return jdbcTemplate.query(sql, commandeMapper);
    }
}