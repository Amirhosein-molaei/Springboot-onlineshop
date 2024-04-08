package com.molaei.service;

import com.molaei.data.UsersDAO;
import com.molaei.data.entities.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsersServiceImpl implements UsersService{

    @Autowired
    UsersDAO usersDAO;

    @Transactional
    @Override
    public void addUsers(Users users) {
        usersDAO.save(users);
    }

    @Override
    public Users findUserByUsername(String username) {
        return usersDAO.findUserByUsername(username);
    }
}
