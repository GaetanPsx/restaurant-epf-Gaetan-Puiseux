package fr.epf.restaurant.dao;

import fr.epf.restaurant.dto.CommandeClientDto;

import java.util.List;

public interface CommandeClientDao {

    List<CommandeClientDto> findAll();
}