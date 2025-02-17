package com.logan.diabetics.dao;

import com.logan.diabetics.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDao extends JpaRepository<AppUser, String> {
    Optional<AppUser> findByUsername(String username);
}
