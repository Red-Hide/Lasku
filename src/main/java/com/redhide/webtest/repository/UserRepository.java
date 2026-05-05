package com.redhide.webtest.repository;

import com.redhide.webtest.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
