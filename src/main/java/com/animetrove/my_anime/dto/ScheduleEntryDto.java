package com.animetrove.my_anime.dto;

public record ScheduleEntryDto(
        Integer id,
        Integer episode,
        Long airingAt,
        ScheduleMediaDto media) {
}
