package com.fitness.userservics.Controller;


import com.fitness.userservics.Dto.RegisterRequst;
import com.fitness.userservics.Dto.UserResponce;
import com.fitness.userservics.Services.UserServics;
import com.fitness.userservics.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {


    public UserController(UserServics userServics) {
        this.userServics = userServics;
    }

    private UserServics userServics;

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponce> getUserProfile(@PathVariable String userId) {
        return ResponseEntity.ok(userServics.getuserProfile(userId));
    }


    @PostMapping("/register")
    public ResponseEntity<UserResponce> register(@RequestBody RegisterRequst requst){

        return ResponseEntity.ok(userServics.register(requst));

    }

}
