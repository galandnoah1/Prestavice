package com.galandnoah.prestavice.request;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RequestRepository extends JpaRepository<Request, UUID> {
    Optional<Request> findByCityAndService(String city, String service);
    Optional<Request> findByCity(String city);
    Optional<Request> findByService(String service);
    List<Request> findByUserId(UUID userId);
}
