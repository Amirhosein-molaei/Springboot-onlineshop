package com.molaei.data;

import com.molaei.data.entities.Users;

public interface UsersDAO {

    Users findUserByUsername(String username);

    public void save(Users users);
}
