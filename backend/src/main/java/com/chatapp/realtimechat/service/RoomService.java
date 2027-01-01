package com.chatapp.realtimechat.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chatapp.realtimechat.dto.RoomRequest;
import com.chatapp.realtimechat.dto.RoomResponse;
import com.chatapp.realtimechat.entity.Room;
import com.chatapp.realtimechat.entity.User;
import com.chatapp.realtimechat.repository.RoomRepository;
import com.chatapp.realtimechat.repository.UserRepository;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public RoomService(RoomRepository roomRepository,
                       UserRepository userRepository) {
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public RoomResponse createRoom(RoomRequest request, Long userId) {

        if (roomRepository.existsByName(request.getName())) {
            throw new IllegalArgumentException("Room name already exists");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        Room room = new Room();
        room.setName(request.getName());
        room.setType(request.getType());
        room.setCreatedBy(user);

        Room savedRoom = roomRepository.save(room);

        RoomResponse response = new RoomResponse();
        response.setId(savedRoom.getId());
        response.setName(savedRoom.getName());
        response.setType(savedRoom.getType());
        response.setCreatedById(user.getId());
        response.setCreatedAt(savedRoom.getCreatedAt());

        return response;
    }

    @Transactional(readOnly = true)
    public List<RoomResponse> getAllRooms() {

        return roomRepository.findAll()
                .stream()
                .map(room -> {
                    RoomResponse response = new RoomResponse();

                    response.setId(room.getId());
                    response.setName(room.getName());
                    response.setType(room.getType());
                    response.setCreatedById(
                            room.getCreatedBy().getId());
                    response.setCreatedAt(room.getCreatedAt());

                    return response;
                })
                .toList();
    }
}