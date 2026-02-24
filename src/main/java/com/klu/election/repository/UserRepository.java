package com.klu.election.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.election.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
}