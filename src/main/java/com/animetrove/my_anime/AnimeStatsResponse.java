package com.animetrove.my_anime;

public record AnimeStatsResponse(
        long total,
        long watching,
        long completed,
        long dropped) {
}