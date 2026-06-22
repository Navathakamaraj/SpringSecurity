package navatha.example.springSecurity.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import navatha.example.springSecurity.dto.LoginRequestDto;
import navatha.example.springSecurity.entity.Users;
import navatha.example.springSecurity.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired 
    private UserService userService;


    @PostMapping("/register")
    public Users postMethodName(@RequestBody Users user) {
            return userService.register(user) ;
    }

    @PostMapping("/login")
    public String postMethodlogin(@RequestBody LoginRequestDto loginRequest) {
      
        
        return userService. verify(loginRequest);
    }

    @GetMapping("/hello")
    public String getMethodName() {
        return "hi";
    }
    

    
    
    
}
