package com.example.demo.Service;

import java.util.List;

import com.example.demo.Model.UserData;

public interface UserInterface {
    public List<UserData> getList();
    public boolean addList(UserData ud);
    public boolean loginList(UserData ud);
    public boolean logoutList(UserData ud);

    

    // addPost

    public boolean addPost(UserData ud);

}
//  UserInterface {
    
// }
