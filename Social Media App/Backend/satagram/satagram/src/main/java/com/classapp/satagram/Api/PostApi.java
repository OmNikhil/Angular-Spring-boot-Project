package com.classapp.satagram.Api;

import java.io.File;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.classapp.satagram.Model.PostModel;
import com.classapp.satagram.Services.LikesService;
import com.classapp.satagram.Services.PostService;
import com.classapp.satagram.Services.UserService;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
public class PostApi {
    PostService postService;
    UserService user;
    LikesService likesService;
    
     /*post */

    public PostApi(PostService postService, UserService user, LikesService likesService) {
        this.postService = postService;
        this.user = user;
        this.likesService = likesService;
    }

    @GetMapping("/getPosts")
    public List<PostModel> getMethodPosts(){
        return postService.getPosts();
    }

    @PostMapping("/addPosts")
    public PostModel postMethodPosts(
        // @RequestParam String profileUrl,
        @RequestParam String userId,
        @RequestParam MultipartFile imageUrl,
        // @RequestParam int likes,
        // @RequestParam int comments,
        @RequestParam String description
    ){
        try {
            
            String imageName = imageUrl.getOriginalFilename();

            List<PostModel> p = postService.findPostById(imageName);

            if (postService !=null && !p.isEmpty()) {
                System.out.println("Duplicate image detected: " + imageName);
                return p.get(0);
            }


            String path = "C:/Users/nikhi/OneDrive/Desktop/JavaFullStack/Angular & Spring-boot Project/Social Media App/Backend/satagram//satagram//src/main/resources/static/images/"+imageName;

            File file = new File(path);
            imageUrl.transferTo(file);

            PostModel pd = new PostModel();
            // pd.setProfileUrl(profileUrl);
            pd.setUserId(userId);
            pd.setImageUrl(imageName);
            // pd.setLikes(likes);
            // pd.setComments(comments);
            pd.setDescription(description);
            System.out.println(pd);
            postService.setPosts(pd);
            return pd;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /*------------------------------- */
}
