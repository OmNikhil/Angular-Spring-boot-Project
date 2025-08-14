package com.example.demo.Api;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Model.UserData;
import com.example.demo.Service.UserService;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@CrossOrigin(origins = "http://localhost:4200/")
public class UserApi {

    UserService us;
    private List<UserData> logoutList = new ArrayList<>();

    public UserApi(UserService us){
        this.us=us;
    }
    
    @GetMapping("/getList")
    public List<UserData> getMethodName() {
        return us.getList();
    }

    @PostMapping("/addList")
    public boolean postMethodRegister(
        @RequestParam String fname, 
        @RequestParam String lname, 
        @RequestParam String email,
        @RequestParam String password,
        @RequestParam String cpassword,
        @RequestParam MultipartFile image ) {

        try {
            String imageName = image.getOriginalFilename();
            System.out.println(imageName);
            return true;
        } catch (Exception e) {
            // TODO: handle exception
            return false;
        }


            
    }

    @PostMapping("/loginList")
    public boolean postMethodLogin(@RequestBody UserData entity) {
        //TODO: process POST request
        boolean isValid = us.loginList(entity);
        if (isValid) {
            // Simulate user session by storing in memory
            logoutList.add(entity);
        }
        return isValid;
    }

    @PostMapping("/logoutList")
    public boolean postMethodLogout(@RequestBody UserData user) {
        return logoutList.removeIf(us -> us.getId() == user.getId());
    }

    //--------------------------------------

   
    



    
  

}
