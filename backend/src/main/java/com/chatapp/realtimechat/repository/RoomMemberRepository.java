package com.chatapp.realtimechat.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chatapp.realtimechat.entity.RoomMember;
import com.chatapp.realtimechat.entity.RoomMemberId;

@Repository
public interface RoomMemberRepository
        extends JpaRepository<RoomMember, RoomMemberId> {

    List<RoomMember> findByUserId(Long userId);

    List<RoomMember> findByRoomId(Long roomId);

    boolean existsByRoomIdAndUserId(Long roomId, Long userId);

    void deleteByRoomIdAndUserId(Long roomId, Long userId);

}