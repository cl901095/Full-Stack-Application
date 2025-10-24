package com.application.Fullstack_backend.controller;

import com.application.Fullstack_backend.exception.UserNotFoundException;
import com.application.Fullstack_backend.model.User;
import com.application.Fullstack_backend.repository.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
public class UserController {

    @Autowired
    private Userrepository userrepository;

    @PostMapping("/user")
    User user(@RequestBody User newuser){
        return  userrepository.save(newuser );
    }

    @GetMapping("allusers")
    List<User> getAllusers(){
        return userrepository.findAll();
    }

    @GetMapping("user/{id}")
    User getUserById(@PathVariable Long id){
        return userrepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException(id));
    }

    @PutMapping("user/{id}")
    User UpdateUserByID(@RequestBody User newuser,@PathVariable Long id){
            return userrepository.findById(id)
                    .map(user->{
                       user.setUsername(newuser.getUsername());
                       user.setName(newuser.getName());
                        user.setEmail(newuser.getEmail());
                       return userrepository.save(user);
                    }).orElseThrow(()->new UserNotFoundException(id));
        }

        @DeleteMapping("user/{id}")
        String deleteByID(@PathVariable Long id) {
            if (!userrepository.existsById(id)) {
                throw new UserNotFoundException(id);
            }
            userrepository.deleteById(id);

            return "User with id "+id+" has been delted sccussfully";

    }
    }


