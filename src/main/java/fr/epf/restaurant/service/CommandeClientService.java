package fr.epf.restaurant.service;

import fr.epf.restaurant.dto.*;
import org.springframework.http.ResponseEntity;
import fr.epf.restaurant.dto.PreparerCommandeResponseDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CommandeClientService {

    List<CommandeClientDto> getAll();

    CommandeClientDetailDto getDetailById(Long id);

    CommandeClientDto create(CreateCommandeClientRequestDto request);

    ResponseEntity<PreparerCommandeResponseDto> preparer(Long id);

    ResponseEntity<CommandeClientDto> servir(Long id);

    ResponseEntity<Void> delete(Long id);
}