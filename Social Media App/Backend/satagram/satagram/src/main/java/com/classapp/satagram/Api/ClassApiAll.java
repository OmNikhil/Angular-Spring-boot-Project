package com.classapp.satagram.Api;


import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;


@RestController

public class ClassApiAll {
    
    // UserService userService;
    // PostService postService;
    // LikesService likesService;

    // public ClassApiAll(UserService userservice, PostService postservice, LikesService likesservice) {
    //     this.userService = userservice;
    //     this.postService = postservice;
    //     this.likesService = likesservice;
    // }

    // /*users */
    //  @GetMapping("/GuestList")
    // public List<UserModel> getMethodUsers(){
    //     return userService.getUsers();
    // }

    // /*Sign Up*/

    // @PostMapping("/SignUp")
    // public boolean postMethodSignup(@RequestBody UserModel userModel){
    //     try {
    //         userService.SetSignup(userModel);
    //         return true;
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //         return false;
    //     }
    // }

    // /*Login*/

    // @PostMapping("/Login")
    // public boolean postMethodLogin(@RequestBody UserModel userModel){
    //     return userService.setLogin(userModel);
    // }

    // /*----------------------- */

    // /*post */

    // @GetMapping("/getPosts")
    // public List<PostModel> getMethodPosts(){
    //     return postService.getPosts();
    // }

    // @PostMapping("/Posts")
    // public boolean postMethodPosts(
    //     // @RequestParam String profileUrl,
    //     // @RequestParam String username,
    //     @RequestParam MultipartFile imageUrl
    //     // @RequestParam int likes,
    //     // @RequestParam int comments,
    //     // @RequestParam String description
    // ){
    //     try {
    //         String imageName = imageUrl.getOriginalFilename();
    //         String path = "C:/Users/nikhi/OneDrive/Desktop/JavaFullStack/Class java basic/Securitys/satagram/satagram/src/main/resources/static/images/"+imageName;

    //         File file = new File(path);
    //         imageUrl.transferTo(file);

    //         PostModel pd = new PostModel();
    //         // pd.setProfileUrl(profileUrl);
    //         // pd.setUsername(username);
    //         pd.setImageUrl(imageName);
    //         // pd.setLikes(likes);
    //         // pd.setComments(comments);
    //         // pd.setDescription(description);

    //         postService.setPosts(pd);
    //         return true;
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //         return false;
    //     }
    // }

    // /*------------------------------- */

    // /*likes */

    // @GetMapping("/getLike")
    // public List<LikesModel> getMethodLikes(){
    //     return likesService.getLikes();
    // }

    // @PostMapping("/addLikes")
    // public boolean postmethodLikes(LikesModel likesModel){
    //     return likesService.addLikes(likesModel);
    // }

    // /*----- */


    @GetMapping("/")
    public String getMethod(){
        return new String("test test test...");
    }



}
