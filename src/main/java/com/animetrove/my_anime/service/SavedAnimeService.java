package com.animetrove.my_anime.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.animetrove.my_anime.dto.AnimeStatsResponse;
import com.animetrove.my_anime.entity.AnimeStatus;
import com.animetrove.my_anime.entity.SavedAnime;
import com.animetrove.my_anime.exception.DuplicateResourceException;
import com.animetrove.my_anime.exception.ResourceNotFoundException;
import com.animetrove.my_anime.repository.SavedAnimeRepository;

@Service
public class SavedAnimeService {

    private final SavedAnimeRepository savedAnimeRepository;

    public SavedAnimeService(SavedAnimeRepository savedAnimeRepository) {
        this.savedAnimeRepository = savedAnimeRepository;
    }

    public Page<SavedAnime> getUserAnimeList(String userId, Pageable pageable) {
        return savedAnimeRepository.findByUserId(userId, pageable);
    }

    public Page<SavedAnime> getUserAnimeListByStatus(String userId, AnimeStatus status, Pageable pageable) {
        return savedAnimeRepository.findByUserIdAndStatus(userId, status, pageable);
    }

    public List<SavedAnime> getAllUserAnime(String userId) {
        Sort sort = Sort.by(Sort.Direction.DESC, "updatedAt");
        Pageable pageable = PageRequest.of(0, Integer.MAX_VALUE, sort);
        return savedAnimeRepository.findByUserId(userId, pageable).getContent();
    }

    public Optional<SavedAnime> getUserAnime(String userId, Integer animeId) {
        return savedAnimeRepository.findByUserIdAndAnimeId(userId, animeId);
    }

    public boolean hasUserSavedAnime(String userId, Integer animeId) {
        return savedAnimeRepository.existsByUserIdAndAnimeId(userId, animeId);
    }

    public long countUserAnime(String userId) {
        return savedAnimeRepository.countByUserId(userId);
    }

    public long countUserAnimeByStatus(String userId, AnimeStatus status) {
        return savedAnimeRepository.countByUserIdAndStatus(userId, status);
    }

    public AnimeStatsResponse getUserAnimeStats(String userId) {
        long total = savedAnimeRepository.countByUserId(userId);
        long watching = savedAnimeRepository.countByUserIdAndStatus(userId, AnimeStatus.WATCHING);
        long completed = savedAnimeRepository.countByUserIdAndStatus(userId, AnimeStatus.COMPLETED);
        long dropped = savedAnimeRepository.countByUserIdAndStatus(userId, AnimeStatus.DROPPED);

        return new AnimeStatsResponse(total, watching, completed, dropped);
    }

    public List<SavedAnime> getUserAnimeByIds(String userId, List<Integer> animeIds) {
        return savedAnimeRepository.findByUserIdAndAnimeIdIn(userId, animeIds);
    }

    @Transactional
    public SavedAnime saveUserAnime(String userId, Integer animeId) {
        if (savedAnimeRepository.existsByUserIdAndAnimeId(userId, animeId)) {
            throw new DuplicateResourceException("Anime already in list");
        }

        SavedAnime savedAnime = new SavedAnime(userId, animeId);
        return savedAnimeRepository.save(savedAnime);
    }

    @Transactional
    public SavedAnime updateUserAnime(String userId, Integer animeId, Integer episode, AnimeStatus status) {
        SavedAnime anime = savedAnimeRepository.findByUserIdAndAnimeId(userId, animeId)
                .orElseThrow(() -> new ResourceNotFoundException("Anime not found"));

        if (episode != null) {
            if (episode < 1) {
                throw new IllegalArgumentException("Episode must be at least 1");
            }
            anime.setEpisode(episode);
        }
        if (status != null) {
            anime.setStatus(status);
        }

        return savedAnimeRepository.save(anime);
    }

    @Transactional
    public void removeUserAnime(String userId, Integer animeId) {
        if (!savedAnimeRepository.existsByUserIdAndAnimeId(userId, animeId)) {
            throw new ResourceNotFoundException("Anime not found");
        }
        savedAnimeRepository.deleteByUserIdAndAnimeId(userId, animeId);
    }

}
