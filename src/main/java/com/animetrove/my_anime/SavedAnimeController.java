package com.animetrove.my_anime;

import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import java.net.URI;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Sort;

@RestController
public class SavedAnimeController {
    private final SavedAnimeService savedAnimeService;

    public SavedAnimeController(SavedAnimeService savedAnimeService) {
        this.savedAnimeService = savedAnimeService;
    }

    @GetMapping("/api/users/{userId}/saved-anime")
    public ResponseEntity<Page<SavedAnimeResponse>> getSavedAnime(
            @PathVariable String userId,
            @RequestParam(required = false) AnimeStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "updatedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection) {

        List<String> allowedFields = List.of("updatedAt", "createdAt", "episode", "status");
        if (!allowedFields.contains(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid sort field: " + sortBy + ". Allowed fields: " + allowedFields);
        }

        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        Page<SavedAnime> animeList;
        if (status == null) {
            animeList = savedAnimeService.getUserAnimeList(userId, pageable);
        } else {
            animeList = savedAnimeService.getUserAnimeListByStatus(userId, status, pageable);
        }

        Page<SavedAnimeResponse> response = animeList.map(this::toResponse);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/users/{userId}/saved-anime/all")
    public ResponseEntity<List<SavedAnimeResponse>> getAllUserAnime(
            @PathVariable String userId) {
        List<SavedAnime> animeList = savedAnimeService.getAllUserAnime(userId);
        List<SavedAnimeResponse> response = animeList.stream()
                .map(this::toResponse)
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/users/{userId}/anime/{animeId}")
    public ResponseEntity<SavedAnimeResponse> getUserAnime(
            @PathVariable String userId,
            @PathVariable Integer animeId) {
        SavedAnime anime = savedAnimeService.getUserAnime(userId, animeId)
                .orElseThrow(() -> new ResourceNotFoundException("Anime not found for user"));
        return ResponseEntity.ok(toResponse(anime));
    }

    @GetMapping("/api/users/{userId}/anime/{animeId}/saved")
    public ResponseEntity<Boolean> hasUserSavedAnime(
            @PathVariable String userId,
            @PathVariable Integer animeId) {
        Boolean saved = savedAnimeService.hasUserSavedAnime(userId, animeId);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/api/users/{userId}/saved-anime/count")
    public ResponseEntity<Long> countUserAnime(
            @PathVariable String userId,
            @RequestParam(required = false) AnimeStatus status) {
        Long count;

        if (status == null) {
            count = savedAnimeService.countUserAnime(userId);
        } else {
            count = savedAnimeService.countUserAnimeByStatus(userId, status);
        }

        return ResponseEntity.ok(count);
    }

    @DeleteMapping("/api/users/{userId}/anime/{animeId}")
    public ResponseEntity<Void> deleteAnimeFromList(
            @PathVariable String userId,
            @PathVariable Integer animeId) {
        savedAnimeService.removeUserAnime(userId, animeId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/api/users/{userId}/anime/{animeId}")
    public ResponseEntity<SavedAnimeResponse> addAnimeToList(
            @PathVariable String userId,
            @PathVariable Integer animeId) {
        SavedAnime anime = savedAnimeService.saveUserAnime(userId, animeId);
        URI location = URI.create("/api/users/" + userId + "/anime/" + animeId);
        return ResponseEntity.created(location).body(toResponse(anime));
    }

    @PatchMapping("/api/users/{userId}/anime/{animeId}")
    public ResponseEntity<SavedAnimeResponse> updateAnimeProgress(
            @PathVariable String userId,
            @PathVariable Integer animeId,
            @RequestBody @Valid UpdateAnimeRequest request) {
        SavedAnime updated = savedAnimeService.updateUserAnime(
                userId,
                animeId,
                request.episode(),
                request.status());

        return ResponseEntity.ok(toResponse(updated));
    }

    @GetMapping("/api/users/{userId}/saved-anime/stats")
    public ResponseEntity<AnimeStatsResponse> getUserAnimeStats(
            @PathVariable String userId) {
        AnimeStatsResponse stats = savedAnimeService.getUserAnimeStats(userId);
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/api/users/{userId}/anime/batch")
    public ResponseEntity<List<SavedAnimeResponse>> getUserAnimeByIds(
            @PathVariable String userId,
            @RequestParam List<Integer> animeIds) {
        List<SavedAnime> anime = savedAnimeService.getUserAnimeByIds(userId, animeIds);
        return ResponseEntity.ok(anime.stream().map(this::toResponse).toList());
    }

    private SavedAnimeResponse toResponse(SavedAnime anime) {
        return new SavedAnimeResponse(
                anime.getUserId(),
                anime.getAnimeId(),
                anime.getStatus(),
                anime.getEpisode(),
                anime.getCreatedAt(),
                anime.getUpdatedAt());
    }

}
