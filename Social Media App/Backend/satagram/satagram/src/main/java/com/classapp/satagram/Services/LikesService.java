package com.classapp.satagram.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.classapp.satagram.Model.LikesModel;
import com.classapp.satagram.Repository.LikesRepo;

@Service
public class LikesService {
    LikesRepo likesRepo;

    LikesService(LikesRepo likesrepo){
        likesRepo=likesrepo;
    }

    public List<LikesModel> getLikes(){
        return likesRepo.findAll();
    }
    
    public LikesModel addLikes(LikesModel likesModel) {
        return likesRepo.save(likesModel);
    }

    public List<LikesModel> findLikeById(String likeId) {
        return likesRepo.findByLikeId(likeId);
    }

    public boolean isLikeExists(String likeId) {
        List<LikesModel> likes = findLikeById(likeId);
        return !likes.isEmpty();
    }

  

   
}
