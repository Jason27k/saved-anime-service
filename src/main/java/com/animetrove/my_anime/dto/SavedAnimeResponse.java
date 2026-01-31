package com.animetrove.my_anime.dto;

import java.time.OffsetDateTime;

import com.animetrove.my_anime.entity.AnimeStatus;

public record SavedAnimeResponse(
        String userId,
        Integer animeId,
        AnimeStatus status,
        Integer episode,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
}
