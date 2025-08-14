package com.classapp.satagram.Api;

import java.util.List;

// import org.apache.catalina.connector.Response;
// import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.classapp.satagram.Model.UserModel;
import com.classapp.satagram.Services.UserService;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
public class UserApi {
    UserService userService;

    public UserApi(UserService userService) {
        this.userService = userService;
    }

    /*users */
     @GetMapping("/GuestList")
    public List<UserModel> getMethodUsers(){
        return userService.getUsers();
    }

    /*Sign Up*/

    @PostMapping("/SignUp")
    public boolean postMethodSignup(@RequestBody UserModel userModel){
        try {
            userService.SetSignup(userModel);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /*Login*/

    @PostMapping("/Login")
    public UserModel postMethodLogin(@RequestBody UserModel userModel){
        // return userService.setLogin(userModel);
        if (userService.SetSignup(userModel)) {

            System.out.println("---------------------------");

            List<UserModel> u = userService.findUserById(userModel.getEmail());
            for(int i=0; i< u.size(); i++){

                System.out.println(u.get(i).getId());
                System.out.println(u.get(i).getFullname());

            }

            return u.get(0);
        }

        return null;
    }


    // @PostMapping("/Logout")
    // public String logoutUser() {
    //     System.out.println("User logged out");
    //     return "Logout successful";
    // }



    


    /*----------------------- */
    

    
}
