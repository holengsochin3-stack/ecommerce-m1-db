package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<Object> findByUsernameAndIsActiveTrue(String username);
}