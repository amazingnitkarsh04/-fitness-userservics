package com.fitness.userservics.Services;


import com.fitness.userservics.Dto.RegisterRequst;
import com.fitness.userservics.Dto.UserResponce;
import com.fitness.userservics.Repository.UserRepository;
import com.fitness.userservics.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServics {

    @Autowired
    private UserRepository  userRepository;


    public UserResponce register(RegisterRequst requst){

        if(userRepository.existsByEmail(requst.getEmail())){
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setEmail(requst.getEmail());
        user.setPassword(requst.getPassword());
        user.setFirstName(requst.getFirstName());
        user.setLastName(requst.getLastName());
        User savedUser=  userRepository.save(user);

        UserResponce userResponce = new UserResponce();
        userResponce.setId(savedUser.getId());
        userResponce.setEmail(savedUser.getEmail());
        userResponce.setPassword(savedUser.getPassword());
        userResponce.setFirstName(savedUser.getFirstName());
        userResponce.setLastName(savedUser.getLastName());
        userResponce.setCreatedat(savedUser.getCreatedat());
        userResponce.setUpdatedat(savedUser.getUpdatedat());

        return userResponce;



    }
    public UserResponce getuserProfile(String userId) {
        User savedUser= userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserResponce userResponce = new UserResponce();
        userResponce.setId(savedUser.getId());
        userResponce.setEmail(savedUser.getEmail());
        userResponce.setPassword(savedUser.getPassword());
        userResponce.setFirstName(savedUser.getFirstName());
        userResponce.setLastName(savedUser.getLastName());
        userResponce.setCreatedat(savedUser.getCreatedat());
        userResponce.setUpdatedat(savedUser.getUpdatedat());

        return userResponce;
    }

}
