package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Model.UserData;
import com.example.demo.Repo.UserRepo;

@Service
public class UserService implements UserInterface {

    UserRepo userRepo;

    public UserService(UserRepo userRepo){
        this.userRepo=userRepo;
    }
    
    public boolean addUser(UserData userData){
        try {

            userRepo.save(userData);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean userLogin(UserData userData){
        try {

            UserData user = userRepo.findByUsernameAndEmailAndPassword(
                userData.getUsername(), 
                userData.getEmail(), 
                userData.getPassword());
                
            return user != userData;
            // userRepo.save(userData);
            // return true;
        } catch (Exception e) {
            return false;
        }
    }


    public List<UserData> getList(){
        return userRepo.findAll();
    }
    
}
