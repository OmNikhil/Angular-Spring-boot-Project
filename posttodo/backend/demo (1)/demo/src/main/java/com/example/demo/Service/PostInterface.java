package com.example.demo.Service;

import java.util.List;

import com.example.demo.Model.PostData;

public interface PostInterface {
    
    public boolean addPost(PostData postData);

    public List<PostData> viewList();

    public boolean delete(PostData postData);
}
