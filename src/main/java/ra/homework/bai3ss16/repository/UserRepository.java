package ra.homework.bai3ss16.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.homework.bai3ss16.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}