package navatha.example.springSecurity.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import navatha.example.springSecurity.dto.LoginRequestDto;
import navatha.example.springSecurity.entity.Users;
import navatha.example.springSecurity.repo.UsersRepo;
import navatha.example.springSecurity.security.JwtService;

@Service
public class UserService {
    
    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

     @Autowired
    private JwtService jwtservice;

    public Users register(Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return usersRepo.save(user);
    }

    public String verify(LoginRequestDto loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginRequest.getEmail(),
                loginRequest.getPassword()
            )
        );

        if (authentication.isAuthenticated()) {
            return jwtservice.generateToken(loginRequest.getEmail());
        } else {
            return "Invalid credentials!";
        }
    }
}
