package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Model.PostData;
import com.example.demo.Repo.PostRepo;

@Service
public class PostService implements PostInterface {
    
    PostRepo postRepo;
    
    public PostService(PostRepo postRepo){
        this.postRepo=postRepo;
    }

    public boolean addPost(PostData postData){
        try {
            postRepo.save(postData);
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    public List<PostData> viewList(){
        return postRepo.findAll();
    }


    public boolean delete(PostData postData){
        postRepo.delete(postData);
        return true;
    }
}
