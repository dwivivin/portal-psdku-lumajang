package com.portalpolinema.backend.sarpras;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SarprasRepository extends JpaRepository<Sarpras, Integer> {
    Optional<Sarpras> findBySlug(String slug);
}
