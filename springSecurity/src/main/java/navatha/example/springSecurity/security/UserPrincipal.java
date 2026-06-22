package navatha.example.springSecurity.security;

import java.util.Collection;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import io.jsonwebtoken.lang.Collections;
import navatha.example.springSecurity.entity.Users;

public class UserPrincipal implements UserDetails{

   
    private Users user;
    public UserPrincipal(Users user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
      }

    @Override
    public @Nullable String getPassword() {
       return  user.getPassword();

    }

    @Override
    public String getUsername() {
        return user.getEmail();
    }
    
}
