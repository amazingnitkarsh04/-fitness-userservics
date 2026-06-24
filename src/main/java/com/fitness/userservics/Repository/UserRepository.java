package com.fitness.userservics.Repository;

import com.fitness.userservics.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  UserRepository extends JpaRepository<User ,String> {

    boolean existsByEmail(String email);
}
