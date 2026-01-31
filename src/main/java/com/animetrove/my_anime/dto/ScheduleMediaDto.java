package com.animetrove.my_anime.dto;

public record ScheduleMediaDto(
        Integer id,
        Integer idMal,
        TitleDto title,
        CoverImageDto coverImage,
        String bannerImage,
        String format,
        Integer popularity,
        Boolean isAdult) {
}
