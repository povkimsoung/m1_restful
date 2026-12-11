package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

// declare query method - DOM
// SELECT EXISTS (SELECT 1 FORM users WHERE username =?)
    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);

    boolean existsByUsernameAndIsActive(String username, Boolean isActive);

    Optional<User> findByUsernameAndIsActiveTrue(String username);

    List<User> findByFullNameStartsWithIgnoreCase(String fullName);

    List<User> findByFullNameContainsIgnoreCase(String fullName);


}
