package com.galandnoah.prestavice.avis;

import com.galandnoah.prestavice.avis.entity.Avis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface AvisRepository extends JpaRepository<Avis, UUID> {

    List<Avis> findByArtisanId(UUID artisanId);

    List<Avis> findByUserId(UUID userId);

    @Query("SELECT AVG(a.rating) FROM Avis a WHERE a.artisan.id = :artisanId")
    Double findAverageRatingByArtisanId(@Param("artisanId") UUID artisanId);

    boolean existsByArtisanIdAndUserId(UUID artisanId, UUID userId);
}