package com.animetrove.my_anime;

import jakarta.validation.constraints.Min;

public record UpdateAnimeRequest(
        @Min(value = 1, message = "Episode must be at least 1") Integer episode,
        AnimeStatus status) {
}