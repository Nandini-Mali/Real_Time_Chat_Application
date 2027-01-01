package com.chatapp.realtimechat.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chatapp.realtimechat.entity.Room;
import com.chatapp.realtimechat.entity.RoomMember;
import com.chatapp.realtimechat.entity.RoomMemberId;
import com.chatapp.realtimechat.entity.RoomRole;
import com.chatapp.realtimechat.entity.User;
import com.chatapp.realtimechat.repository.RoomMemberRepository;
import com.chatapp.realtimechat.repository.RoomRepository;
import com.chatapp.realtimechat.repository.UserRepository;

@Service
public class RoomMemberService {

    private final RoomMemberRepository roomMemberRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public RoomMemberService(
            RoomMemberRepository roomMemberRepository,
            RoomRepository roomRepository,
            UserRepository userRepository) {

        this.roomMemberRepository = roomMemberRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void joinRoom(Long roomId, Long userId) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Room not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        RoomMemberId memberId = new RoomMemberId();
        memberId.setRoomId(roomId);
        memberId.setUserId(userId);

        if (roomMemberRepository.existsById(memberId)) {
            throw new IllegalArgumentException(
                    "User is already a member of this room");
        }

        RoomMember member = new RoomMember();
        member.setId(memberId);
        member.setRoom(room);
        member.setUser(user);
        member.setRole(RoomRole.MEMBER);

        roomMemberRepository.save(member);
    }

    @Transactional
    public void leaveRoom(Long roomId, Long userId) {

        RoomMemberId memberId = new RoomMemberId();
        memberId.setRoomId(roomId);
        memberId.setUserId(userId);

        if (!roomMemberRepository.existsById(memberId)) {
            throw new IllegalArgumentException(
                    "User is not a member of this room");
        }

        roomMemberRepository.deleteById(memberId);
    }
}