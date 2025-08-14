package com.classapp.satagram.Repository;

import java.util.List;
// import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.classapp.satagram.Model.UserModel;

@Repository
public interface UserRepo extends JpaRepository<UserModel, Long> {

    // Optional<UserModel> findByEmailAndPassword(String email, String password);
    // UserModel findByEmail(String email);
    List<UserModel> findByEmail(String userId);
    
}
