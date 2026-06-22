package navatha.example.springSecurity.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import navatha.example.springSecurity.entity.Users;

@Repository
public interface UsersRepo extends JpaRepository<Users, Long> {
    
    public Users findByEmail(String email);
    
}
