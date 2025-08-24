package com.mainprofile.ecommerce.repository;


import com.mainprofile.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    public User findByUserName(String userName);
}
