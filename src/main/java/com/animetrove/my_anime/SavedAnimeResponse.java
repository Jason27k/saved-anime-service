package com.animetrove.my_anime;

import java.time.OffsetDateTime;

public record SavedAnimeResponse(
        String userId,
        Integer animeId,
        AnimeStatus status,
        Integer episode,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
}
