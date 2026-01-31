package com.animetrove.my_anime.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.animetrove.my_anime.entity.AnimeStatus;
import com.animetrove.my_anime.entity.SavedAnime;

public interface SavedAnimeRepository extends JpaRepository<SavedAnime, Long> {
    Page<SavedAnime> findByUserId(String userId, Pageable pageable);

    Page<SavedAnime> findByUserIdAndStatus(String userId, AnimeStatus status, Pageable pageable);

    Optional<SavedAnime> findByUserIdAndAnimeId(String userId, Integer animeId);

    List<SavedAnime> findByUserIdAndAnimeIdIn(String userId, List<Integer> animeIds);

    boolean existsByUserIdAndAnimeId(String userId, Integer animeId);

    long countByUserId(String userId);

    long countByUserIdAndStatus(String userId, AnimeStatus status);

    void deleteByUserIdAndAnimeId(String userId, Integer animeId);
}