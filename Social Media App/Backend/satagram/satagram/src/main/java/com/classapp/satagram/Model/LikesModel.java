package com.classapp.satagram.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LikesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    String likeId;
    String postId;
    String userId;

    public LikesModel() {
    }

    public LikesModel(long id, String likeId, String postId, String userId) {
        this.id = id;
        this.likeId = likeId;
        this.postId = postId;
        this.userId = userId;
    }
    
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getLikeId() {
        return likeId;
    }
    public void setLikeId(String likeId) {
        this.likeId = likeId;
    }
    public String getPostId() {
        return postId;
    }
    public void setPostId(String postId) {
        this.postId = postId;
    }
    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }

   
    

}
