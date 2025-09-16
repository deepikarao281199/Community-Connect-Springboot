package com.springproject.communityconnect.service;

import com.springproject.communityconnect.bean.ActivityBean;
import com.springproject.communityconnect.bean.UserBean;
import com.springproject.communityconnect.entity.ActivityEntity;
import com.springproject.communityconnect.entity.ParticipantEntity;
import com.springproject.communityconnect.entity.UserEntity;

import java.util.List;

public interface EmailService {

    void sendEmail(String to, String subject, String text);

    void sendWelcomeEmail(UserBean userBean);

    void sendActivityRegistrationEmail(ActivityEntity activityEntity, UserEntity userEntity);

    void sendActivityUnregistrationEmail(ActivityEntity activityEntity, UserEntity userEntity);

    void sendBulkActivityDeletionEmail(ActivityBean activityBean, List<UserBean> participantBeanList);
}
