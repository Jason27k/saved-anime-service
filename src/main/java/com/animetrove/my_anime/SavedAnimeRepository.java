package com.animetrove.my_anime;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SavedAnimeRepository extends JpaRepository<SavedAnime, Long> {
    Page<SavedAnime> findByUserId(String userId, Pageable pageable);

    Page<SavedAnime> findByUserIdAndStatus(String userId, AnimeStatus status, Pageable pageable);

    Optional<SavedAnime> findByUserIdAndAnimeId(String userId, Integer animeId);

    boolean existsByUserIdAndAnimeId(String userId, Integer animeId);

    long countByUserId(String userId);

    long countByUserIdAndStatus(String userId, AnimeStatus status);

    void deleteByUserIdAndAnimeId(String userId, Integer animeId);
}