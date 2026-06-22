package navatha.example.springSecurity.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import navatha.example.springSecurity.security.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;
    
    @Bean
    public SecurityFilterChain securityFiletrChain( HttpSecurity ram)throws Exception {

        ram.csrf(csrf -> csrf.disable());

        ram.sessionManagement( session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));


         ram.authorizeHttpRequests(auth -> auth
                                        .requestMatchers("/auth/register","/auth/login")
                                        .permitAll()
                                        .anyRequest()
                                        .authenticated()
        );

        ram.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return ram.build();

    }


    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder(12);}

   @Bean
   public AuthenticationManager autheticationManager(AuthenticationConfiguration config) throws Exception{
    return config.getAuthenticationManager();
   }
    
}
