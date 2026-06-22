package navatha.example.springSecurity.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private static final String SECRET="MJHBHWBBCBCKWDBIWEBCNDBIEWWBFIWECDCNKNIUEWNFIIJEWNNNNKNWFIWW";
    
    private SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(
            SECRET.getBytes());
    }

    public String generateToken(String email){
        return Jwts.builder()
            .subject(email)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis()+1000*60*60))
            .signWith(getSigningKey())
            .compact();
    }
    
    public String extractEmail(String token){
        return Jwts.parser()
        .verifyWith(getSigningKey())
        .build()
        .parseSignedClaims(token)
        .getPayload()
        .getSubject();
    }

    public boolean validateToken(String token){
        try{
            Jwts.parser()
        .verifyWith(getSigningKey())
        .build()
        .parseSignedClaims(token);
        return true;
        }
        catch(JwtException e){
            return false;

        }
    }
}
