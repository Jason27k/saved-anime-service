package com.animetrove.my_anime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.animetrove.my_anime.dto.ScheduleEntryDto;

import java.util.List;

@Component
public class CacheServiceClient {

    private final RestClient restClient;

    public CacheServiceClient(@Value("${cache.service.url:http://localhost:8081}") String cacheServiceUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(cacheServiceUrl)
                .build();
    }

    /**
     * Get schedule for date range from cache service
     */
    public List<ScheduleEntryDto> getSchedule(Long startTimestamp, Long endTimestamp) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/schedule")
                        .queryParam("start", startTimestamp)
                        .queryParam("end", endTimestamp)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<ScheduleEntryDto>>() {
                });
    }
}