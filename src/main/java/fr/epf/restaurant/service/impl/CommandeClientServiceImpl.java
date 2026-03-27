package fr.epf.restaurant.service.impl;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dto.CommandeClientDetailDto;
import fr.epf.restaurant.dto.CommandeClientDto;
import fr.epf.restaurant.service.CommandeClientService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommandeClientServiceImpl implements CommandeClientService {

    private final CommandeClientDao commandeClientDao;

    public CommandeClientServiceImpl(CommandeClientDao commandeClientDao) {
        this.commandeClientDao = commandeClientDao;
    }

    @Override
    public List<CommandeClientDto> getAll() {
        return commandeClientDao.findAll();
    }

    @Override
    public CommandeClientDetailDto getDetailById(Long id) {
        return commandeClientDao.findDetailById(id);
    }
}