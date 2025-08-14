package com.example.demo.Api;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.UserData;
import com.example.demo.Service.UserService;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
public class UserApi {

    UserService userService;

    public UserApi(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/addUsers")
    public boolean postMethodRegister(@RequestBody UserData userData) {
        if (!userData.getPassword().equals(userData.getConfirmpassword())) {
        return false;
    }
        try {
            userService.addUser(userData);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    // @PostMapping("/addUsers")
    // public boolean postMethodName(
    //     @RequestParam String fullname,
    //     @RequestParam String username,
    //     @RequestParam String email,
    //     @RequestParam String password,
    //     @RequestParam String confirmpassword) {
    //     if (!password.equals(confirmpassword)) {
    //         return false;
    //     }
    //     try {
    //         UserData ud = new UserData();
    //         ud.setFullname(fullname);
    //         ud.setUsername(username);
    //         ud.setEmail(email);
    //         ud.setPassword(password);
    //         ud.setConfirmpassword(confirmpassword);
    //         userService.addUser(ud);
    //         return true;
    //     } catch (Exception e) {
    //         return false;
    //     }
    // }

    @PostMapping("/usersLogin")
    public boolean postMethodLogin(@RequestBody UserData entity) {
        try {
            userService.userLogin(entity);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    // @PostMapping("/usersLogin")
    // public boolean postMethodName(
    //     @RequestParam String username,
    //     @RequestParam String email,
    //     @RequestParam String password) {
    //     try {
    //         UserData ud = new UserData();
    //         ud.setUsername(username);
    //         ud.setEmail(email);
    //         ud.setPassword(password);
    //         userService.userLogin(ud);
    //         return true;
    //     } catch (Exception e) {
    //         return false;
    //     }
    // }
    

    @GetMapping("/getUsers")
    public List<UserData> getMethodName() {
        return userService.getList();
    }

    
}
