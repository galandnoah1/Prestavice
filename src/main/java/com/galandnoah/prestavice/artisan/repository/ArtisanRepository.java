package com.galandnoah.prestavice.artisan.repository;

import com.galandnoah.prestavice.artisan.entity.Artisan;
import com.galandnoah.prestavice.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ArtisanRepository extends JpaRepository<Artisan, UUID> {
    Optional<Artisan> findByUser(User user);

    List<Artisan> findByCityAndService(String city, String service);
}
