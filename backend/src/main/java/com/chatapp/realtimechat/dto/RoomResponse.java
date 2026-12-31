package com.chatapp.realtimechat.dto;

import java.time.LocalDateTime;

import com.chatapp.realtimechat.entity.RoomType;

public class RoomResponse {

    private Long id;
    private String name;
    private RoomType type;
    private Long createdById;
    private LocalDateTime createdAt;

    public RoomResponse() {
    }

    public RoomResponse(Long id, String name, RoomType type,
                        Long createdById, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.createdById = createdById;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RoomType getType() {
        return type;
    }

    public void setType(RoomType type) {
        this.type = type;
    }

    public Long getCreatedById() {
        return createdById;
    }

    public void setCreatedById(Long createdById) {
        this.createdById = createdById;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}