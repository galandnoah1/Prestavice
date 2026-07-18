package com.galandnoah.prestavice.request;

import com.galandnoah.prestavice.auth.repository.UserRepository;
import com.galandnoah.prestavice.common.security.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class RequestService {
    private final RequestRepository requestRepository;
    private final RequestMapper requestMapper;
    private final UserRepository userRepository;

    // CREATE REQUEST
    public RequestResponse create(CreateRequest requestDTO) {

        Request request = requestMapper.toEntity(requestDTO);
        Request saved = requestRepository.save(request);
        log.info("Nouvelle requête créée avec l'id {}", saved.getId());
        return requestMapper.toResponse(saved);
    }

    // GET REQUEST BY CITY AND SERVICE
    @Transactional
    public List<RequestResponse> getRequestByCityAndService(String city, String service) {
        return requestRepository.findByCityAndService(city, service)
                .stream()
                .map(requestMapper::toResponse)
                .toList();
    }

    // GET REQUEST BY CITY
    public List<RequestResponse> getRequestByCity(String city) {
        return requestRepository.findByCity(city)
                .stream()
                .map(requestMapper::toResponse)
                .toList();
    }

    // GET REQUEST BY ID
    public RequestResponse getRequestById(UUID id) {
        Request request = requestRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Requête introuvable avec l'id : " + id));
        return requestMapper.toResponse(request);
    }

    // UPDATE REQUEST
    public RequestResponse update(UUID id, CreateRequest requestDTO) {
        Request existing = requestRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Requête introuvable avec l'id : " + id));

        existing.setDescription(requestDTO.getDescription());
        existing.setService(requestDTO.getService());
        existing.setCity(requestDTO.getCity());
        existing.setAddress(requestDTO.getAddress());
        existing.setToCall(requestDTO.getToCall());

        Request updated = requestRepository.save(existing);
        log.info("Requête {} mise à jour", id);
        return requestMapper.toResponse(updated);
    }

    // DELETE REQUEST
    public void delete(UUID id) {
        if (!requestRepository.existsById(id)) {
            throw new EntityNotFoundException("Requête introuvable avec l'id : " + id);
        }
        requestRepository.deleteById(id);
        log.info("Requête {} supprimée", id);
    }

    // GET REQUEST BY SERVICE
    public List<RequestResponse> getRequestByService(String service) {
        return requestRepository.findByService(service)
                .stream()
                .map(requestMapper::toResponse)
                .toList();
    }

    // GET ALL REQUESTS
    public List<RequestResponse> getAllRequest() {
        return requestRepository.findAll()
                .stream()
                .map(requestMapper::toResponse)
                .toList();
    }

    // GET REQUEST PER USER
    @Transactional
    public List<RequestResponse> getRequestPerUser(UUID userId) {
        return requestRepository.findByUserId(userId)
                .stream()
                .map(requestMapper::toResponse)
                .toList();
    }

    @Transactional
    public RequestResponse markAsCompleted(UUID id) {
        Request request = requestRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Requête introuvable avec l'id : " + id));

        UUID currentUserId = SecurityUtils.getCurrentUserId();
        if (!request.getUser().getId().equals(currentUserId) && !SecurityUtils.isAdmin()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Vous ne pouvez modifier que vos propres requêtes");
        }

        request.setIsActive(false);
        Request updated = requestRepository.save(request);
        log.info("Requête {} marquée comme terminée", id);

        return requestMapper.toResponse(updated);
    }
}
