package com.classapp.satagram.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.classapp.satagram.Model.PostModel;

@Repository
public interface PostRepo extends JpaRepository<PostModel, Long> {

    List<PostModel> findByImageUrl(String postId);
    
}
