package com.springproject.communityconnect.dao;

import com.springproject.communityconnect.entity.OrganizerEntity;
import com.springproject.communityconnect.entity.UserEntity;

public interface OrganizerDAO {

    void createOrganizer(OrganizerEntity organizerEntity);

    void update(OrganizerEntity organizerEntity);

    OrganizerEntity findOrganizerByUser(UserEntity userEntity);
}
