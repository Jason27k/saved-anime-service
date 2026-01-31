package com.animetrove.my_anime.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "saved_anime", uniqueConstraints = {
        @UniqueConstraint(name = "uq_saved_anime_user_anime", columnNames = { "user_id", "anime_id" })
}, indexes = {
        @Index(name = "idx_anime_user_id", columnList = "user_id")
})
public class SavedAnime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "anime_id", nullable = false)
    private Integer animeId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AnimeStatus status = AnimeStatus.WATCHING;

    @Column(nullable = false)
    private Integer episode = 1;

    /* ---------- Lifecycle ---------- */

    @PrePersist
    protected void onCreate() {
        OffsetDateTime now = OffsetDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }

    /* ---------- Constructors ---------- */

    protected SavedAnime() {
        // JPA only
    }

    public SavedAnime(String userId, Integer animeId) {
        this.userId = userId;
        this.animeId = animeId;
    }

    /* ---------- Getters & Setters ---------- */

    public Long getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Integer getAnimeId() {
        return animeId;
    }

    public void setAnimeId(Integer animeId) {
        this.animeId = animeId;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public AnimeStatus getStatus() {
        return status;
    }

    public void setStatus(AnimeStatus status) {
        this.status = status;
    }

    public Integer getEpisode() {
        return episode;
    }

    public void setEpisode(Integer episode) {
        this.episode = episode;
    }
}
