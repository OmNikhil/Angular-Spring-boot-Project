package com.classapp.satagram.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.classapp.satagram.Model.LikesModel;

@Repository
public interface LikesRepo extends JpaRepository<LikesModel, Long> {

    List<LikesModel> findByLikeId(String likeId);
    
}
