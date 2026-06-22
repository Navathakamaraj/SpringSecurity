package navatha.example.springSecurity.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import navatha.example.springSecurity.entity.Users;
import navatha.example.springSecurity.repo.UsersRepo;

@Service
public class MyUserDetailsService implements UserDetailsService {
   
    @Autowired
    private  UsersRepo usersRepo;
      @Override
    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {
        
        Users user = usersRepo.findByEmail(userEmail);

        if(user == null)
        throw new UsernameNotFoundException("user not found'");
      
    return  new UserPrincipal(user);

    }
  
    
}
