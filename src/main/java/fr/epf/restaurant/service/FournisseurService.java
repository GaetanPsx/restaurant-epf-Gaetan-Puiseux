package fr.epf.restaurant.service;

import fr.epf.restaurant.dao.FournisseurDao;
import fr.epf.restaurant.model.Fournisseur;
import org.springframework.stereotype.Service;
import fr.epf.restaurant.dto.CatalogueFournisseurDto;
import java.util.List;

@Service
public class FournisseurService {

    private final FournisseurDao fournisseurDao;

    public FournisseurService(FournisseurDao fournisseurDao) {
        this.fournisseurDao = fournisseurDao;
    }

    public List<Fournisseur> getAllFournisseurs() {
        return fournisseurDao.findAll();
    }
    public List<CatalogueFournisseurDto> getCatalogueByFournisseurId(Long id) {
        return fournisseurDao.findCatalogueByFournisseurId(id);
    }
}