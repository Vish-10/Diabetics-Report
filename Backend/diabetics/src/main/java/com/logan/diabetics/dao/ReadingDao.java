package com.logan.diabetics.dao;

import com.logan.diabetics.model.AppUser;
import com.logan.diabetics.model.Reading;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReadingDao extends JpaRepository<Reading, Integer> {
    List<Reading> findByAppUser(AppUser appUser);
}
