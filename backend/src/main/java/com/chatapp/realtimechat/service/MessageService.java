package com.chatapp.realtimechat.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chatapp.realtimechat.dto.MessageRequest;
import com.chatapp.realtimechat.dto.MessageResponse;
import com.chatapp.realtimechat.entity.Message;
import com.chatapp.realtimechat.entity.Room;
import com.chatapp.realtimechat.entity.User;
import com.chatapp.realtimechat.repository.MessageRepository;
import com.chatapp.realtimechat.repository.RoomMemberRepository;
import com.chatapp.realtimechat.repository.RoomRepository;
import com.chatapp.realtimechat.repository.UserRepository;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final RoomMemberRepository roomMemberRepository;

    public MessageService(
            MessageRepository messageRepository,
            RoomRepository roomRepository,
            UserRepository userRepository,
            RoomMemberRepository roomMemberRepository) {

        this.messageRepository = messageRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
        this.roomMemberRepository = roomMemberRepository;
    }

    @Transactional
    public MessageResponse sendMessage(
            MessageRequest request, Long senderId) {

        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Room not found"));

        User sender = userRepository.findById(senderId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        if (!roomMemberRepository.existsById(
                createMemberId(request.getRoomId(), senderId))) {
            throw new IllegalArgumentException(
                    "User is not a member of this room");
        }

        if (messageRepository.existsBySenderIdAndClientMessageId(
                senderId, request.getClientMessageId())) {

            Message existing = messageRepository
                    .findBySenderIdAndClientMessageId(
                            senderId, request.getClientMessageId())
                    .orElseThrow();

            return convertToResponse(existing);
        }

        Message message = new Message();
        message.setRoom(room);
        message.setSender(sender);
        message.setClientMessageId(request.getClientMessageId());
        message.setBody(request.getBody());

        Message savedMessage = messageRepository.save(message);

        return convertToResponse(savedMessage);
    }

    @Transactional(readOnly = true)
    public List<MessageResponse> getMessages(
            Long roomId, Long userId, int page, int size) {

        if (!roomMemberRepository.existsById(
                createMemberId(roomId, userId))) {
            throw new IllegalArgumentException(
                    "User is not a member of this room");
        }

        return messageRepository
                .findByRoomIdOrderByIdDesc(
                        roomId, PageRequest.of(page, size))
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private MessageResponse convertToResponse(Message message) {

        MessageResponse response = new MessageResponse();

        response.setId(message.getId());
        response.setRoomId(message.getRoom().getId());
        response.setSenderId(message.getSender().getId());
        response.setSenderUsername(message.getSender().getUsername());
        response.setClientMessageId(message.getClientMessageId());
        response.setBody(message.getBody());
        response.setCreatedAt(message.getCreatedAt());

        return response;
    }

    private com.chatapp.realtimechat.entity.RoomMemberId createMemberId(
            Long roomId, Long userId) {

        com.chatapp.realtimechat.entity.RoomMemberId id =
                new com.chatapp.realtimechat.entity.RoomMemberId();

        id.setRoomId(roomId);
        id.setUserId(userId);

        return id;
    }
}