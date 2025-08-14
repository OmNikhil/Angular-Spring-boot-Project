package com.example.demo.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.UserData;

@Repository
public interface UserRepo extends JpaRepository<UserData,Long> {

    UserData findByUsernameAndEmailAndPassword(String username, String email, String password);
    
}
