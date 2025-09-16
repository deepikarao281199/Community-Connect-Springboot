package com.springproject.communityconnect.dao;

import com.springproject.communityconnect.entity.OrganizerEntity;
import com.springproject.communityconnect.entity.ParticipantEntity;
import com.springproject.communityconnect.entity.UserEntity;

public interface ParticipantDAO {

    void createParticipant(ParticipantEntity participantEntity);

    ParticipantEntity findParticipantByUser(UserEntity userEntity);

    void update(ParticipantEntity participantEntity);
}
