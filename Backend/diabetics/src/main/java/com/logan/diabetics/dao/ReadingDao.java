package com.logan.diabetics.dao;

import com.logan.diabetics.model.Reading;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReadingDao extends JpaRepository<Reading, Integer> {
}
