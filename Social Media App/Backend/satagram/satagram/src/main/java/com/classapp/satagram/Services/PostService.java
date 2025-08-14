package com.classapp.satagram.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.classapp.satagram.Model.PostModel;
import com.classapp.satagram.Repository.PostRepo;

@Service
public class PostService {
    PostRepo postRepo;

    PostService(PostRepo postrepo){
        postRepo=postrepo;
    }

    public List<PostModel> getPosts(){
        return postRepo.findAll();
    }

    public PostModel setPosts(PostModel postModel){
        // try {
        //     postRepo.save(postModel);
        //     return postModel;
        // } catch (Exception e) {
        //     e.printStackTrace();
        //     return postModel;
        // }
        return postRepo.save(postModel);
    }

    public List<PostModel> findPostById(String postId) {
        List<PostModel> p = postRepo.findByImageUrl(postId);
        return p;
    }
}
