package com.springproject.communityconnect.dao;

import com.springproject.communityconnect.bean.UserBean;
import com.springproject.communityconnect.entity.UserEntity;

public interface UserDAO {

    void createUser(UserEntity user);
    UserEntity findUserByEmail(String email);
    void updateUser(UserEntity user);
}
