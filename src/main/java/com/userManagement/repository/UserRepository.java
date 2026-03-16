package com.userManagement.repository;

import com.userManagement.entity.User;
import com.userManagement.enumeration.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    List<User> findByRole(UserRole userRole);

}
