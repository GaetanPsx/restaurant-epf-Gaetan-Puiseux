package fr.epf.restaurant.service;

import fr.epf.restaurant.dto.CommandeClientDetailDto;
import fr.epf.restaurant.dto.CommandeClientDto;

import java.util.List;

public interface CommandeClientService {

    List<CommandeClientDto> getAll();

    CommandeClientDetailDto getDetailById(Long id);
}