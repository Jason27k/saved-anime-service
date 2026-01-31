package com.animetrove.my_anime.dto;

import java.util.List;

public record WatchlistScheduleResponse(
        List<ScheduleEntryDto> schedules,
        Integer totalCount) {
}