package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindByFullNameStartsWith() {
        String search = "e";

        List<User> users = userRepository.findByFullNameStartsWithIgnoreCase(search);

        assertFalse(users.isEmpty());
        users.forEach(user -> {
            System.out.println("Found user : " + user.getFullName());
            System.out.println("--------------------------------");
        });
    }

}
