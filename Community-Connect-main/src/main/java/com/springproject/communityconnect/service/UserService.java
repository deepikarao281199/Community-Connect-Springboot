package com.springproject.communityconnect.service;

import com.springproject.communityconnect.bean.LoginBean;
import com.springproject.communityconnect.bean.UserBean;

public interface UserService {

    void registerUser(UserBean userBean);

    UserBean verifyUser(LoginBean loginBean);

    UserBean findUserByEmail(String email);
}
