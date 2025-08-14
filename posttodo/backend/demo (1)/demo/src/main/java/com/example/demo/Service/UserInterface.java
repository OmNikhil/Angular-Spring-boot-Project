package com.example.demo.Service;

import java.util.List;

import com.example.demo.Model.UserData;

public interface UserInterface {
    
    public boolean addUser(UserData userData);

    public boolean userLogin(UserData userData);

    public List<UserData> getList();
}
