package com.logan.diabetics.repository;

import com.logan.diabetics.model.AppUser;
import com.logan.diabetics.model.Reading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReadingRepository extends JpaRepository<Reading, Integer> {
    List<Reading> findByAppUser(AppUser appUser);

    @Query("SELECT AVG(r.value) FROM Reading r WHERE r.appUser = :appUser AND r.date >= :fromDate")
    Double findAverageGlucoseLevel(AppUser appUser, LocalDateTime fromDate);
}
