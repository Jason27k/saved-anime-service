package com.animetrove.my_anime.dto;

public record AnimeStatsResponse(
                long total,
                long watching,
                long completed,
                long dropped) {
}