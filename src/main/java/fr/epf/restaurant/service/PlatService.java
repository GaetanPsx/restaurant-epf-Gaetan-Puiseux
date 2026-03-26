package fr.epf.restaurant.service;

import fr.epf.restaurant.dao.PlatDao;
import fr.epf.restaurant.model.Plat;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlatService {

    private final PlatDao platDao;

    public PlatService(PlatDao platDao) {
        this.platDao = platDao;
    }

    public List<Plat> getAllPlats() {
        return platDao.findAll();
    }

    public Plat getPlatById(Long id) {
        return platDao.findById(id);
    }
}