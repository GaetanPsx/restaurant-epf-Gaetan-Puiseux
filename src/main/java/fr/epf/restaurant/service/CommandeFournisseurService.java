package fr.epf.restaurant.service;

import fr.epf.restaurant.dto.CommandeFournisseurDto;
import java.util.List;
import fr.epf.restaurant.dto.CreateCommandeFournisseurRequestDto;
import org.springframework.http.ResponseEntity;
public interface CommandeFournisseurService {


    List<CommandeFournisseurDto> getAll();
    CommandeFournisseurDto getById(Long id);
    CommandeFournisseurDto create(CreateCommandeFournisseurRequestDto request);
    ResponseEntity<CommandeFournisseurDto> envoyer(Long id);
    ResponseEntity<CommandeFournisseurDto> recevoir(Long id);
    ResponseEntity<Void> delete(Long id);
}