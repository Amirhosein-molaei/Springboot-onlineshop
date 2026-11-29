package com.molaei.service;

import com.molaei.data.entities.Users;

public interface UsersService {
    public void addUsers(Users users);
    Users findUserByUsername(String username);
}
