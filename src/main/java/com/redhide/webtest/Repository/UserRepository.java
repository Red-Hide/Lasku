package com.redhide.webtest.Repository;

import com.redhide.webtest.Models.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}
