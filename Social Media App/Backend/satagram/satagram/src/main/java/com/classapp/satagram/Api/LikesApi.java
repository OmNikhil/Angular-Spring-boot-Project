package com.classapp.satagram.Api;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.classapp.satagram.Model.LikesModel;
import com.classapp.satagram.Services.LikesService;
import com.classapp.satagram.Services.PostService;
import com.classapp.satagram.Services.UserService;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
public class LikesApi {
    LikesService likesService;
    PostService postService;
    UserService userService;


    

    /*likes */

    public LikesApi(LikesService likesService, PostService postService, UserService userService) {
        this.likesService = likesService;
        this.postService = postService;
        this.userService = userService;
    }

    @GetMapping("/getLike")
    public List<LikesModel> getMethodLikes(){
        return likesService.getLikes();
    }

    @PostMapping("/addLikes")
    public LikesModel postMethodLikes(@RequestBody LikesModel likesModel) {
        if (likesService.isLikeExists(likesModel.getLikeId())) {
            List<LikesModel> like = likesService.findLikeById(likesModel.getLikeId());
            return like.get(0);
        }

        return likesService.addLikes(likesModel);
    }

    /*----- */
}
