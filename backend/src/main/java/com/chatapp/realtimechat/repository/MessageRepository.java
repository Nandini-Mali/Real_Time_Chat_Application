package com.chatapp.realtimechat.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chatapp.realtimechat.entity.Message;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findByRoomIdOrderByIdDesc(Long roomId, Pageable pageable);

    Optional<Message> findBySenderIdAndClientMessageId(
            Long senderId,
            String clientMessageId
    );

    boolean existsBySenderIdAndClientMessageId(
            Long senderId,
            String clientMessageId
    );

    long countByRoomId(Long roomId);

}
