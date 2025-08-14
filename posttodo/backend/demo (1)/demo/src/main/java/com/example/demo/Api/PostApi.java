package com.example.demo.Api;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Model.PostData;
import com.example.demo.Service.PostService;

import java.io.File;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@CrossOrigin(origins="http://localhost:4200/")
public class PostApi {

    PostService postService;

    public PostApi(PostService postService){
        this.postService=postService;
    }
    
    @PostMapping("/addPosts")
    public boolean postMethodName(
        @RequestParam String title,
        @RequestParam String description,
        @RequestParam MultipartFile image) {
            System.out.println("------------------------------------------------------------------------");

            try {

                String imageName = image.getOriginalFilename();

                System.out.println(imageName);

                String path = "C:/Users/nikhi/OneDrive/Desktop/JavaFullStack/Angular & Spring-boot Project/posttodo/backend/demo (1)/demo/src/main/resources/static/images/" +imageName;
                File file = new File(path);
                image.transferTo(file);
                PostData pd = new PostData();
                pd.setTitle(title);
                pd.setDescription(description);
                pd.setImageUrl(imageName);
                postService.addPost(pd);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        
    }


    @GetMapping("/viewPost")
    public List<PostData> getMethodName() {
        return postService.viewList();
    }
    
    @PostMapping("/deletes")
    public boolean postMethodName(@RequestBody PostData entity) {
        postService.delete(entity);
        return true;
    }
    
}
