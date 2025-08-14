package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Model.UserData;
import com.example.demo.Repo.UserRepo;


@Service
public class UserService implements UserInterface {

    UserRepo ur;
    public UserService(UserRepo ur){
        this.ur=ur;
    }

    @Override
    public List<UserData> getList() {
        // TODO Auto-generated method stub
        return ur.findAll();
    }

    @Override
    public boolean addList(UserData ud) {
        // TODO Auto-generated method stub
        try {
            ur.save(ud);
            return true;
        } catch (Exception e) {
            // TODO: handle exception
            return false;
        }
    }

    

    @Override
    public boolean loginList(UserData ud) {
        // TODO Auto-generated method stub
        try {
            ur.save(ud);
            return true;
        } catch (Exception e) {
            // TODO: handle exception
            return false;
        }
    }

    public boolean logoutList(UserData ud) {
        // TODO Auto-generated method stub
       return true;
    }


    //----------------------

    @Override
    public boolean addPost(UserData ud) {
        // TODO Auto-generated method stub

        try {
            ur.save(ud);
            return true;
        } catch (Exception e) {
            // TODO: handle exception
            return false;
        }
    }
    

    
} 
