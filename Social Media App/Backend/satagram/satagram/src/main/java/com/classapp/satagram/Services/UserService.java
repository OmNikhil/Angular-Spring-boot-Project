package com.classapp.satagram.Services;

import java.util.List;
// import java.util.Optional;

import org.springframework.stereotype.Service;

import com.classapp.satagram.Model.UserModel;
import com.classapp.satagram.Repository.UserRepo;

@Service
public class UserService {
    UserRepo userRepo;

    UserService(UserRepo userrepo){
        userRepo=userrepo;
    }

    public List<UserModel> getUsers(){
        return userRepo.findAll();
    }

   public boolean SetSignup(UserModel userModel){
        try {
            userRepo.save(userModel);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<UserModel> findUserById(String userId) {
       
       List<UserModel> u = userRepo.findByEmail(userId);
        return u;
    }

   
}
