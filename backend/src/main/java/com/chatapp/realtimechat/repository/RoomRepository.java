package com.chatapp.realtimechat.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chatapp.realtimechat.entity.Room;
import com.chatapp.realtimechat.entity.RoomType;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    Optional<Room> findByName(String name);

    List<Room> findByType(RoomType type);

    List<Room> findByCreatedById(Long userId);

    boolean existsByName(String name);

}