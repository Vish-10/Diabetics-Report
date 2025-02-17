package com.logan.diabetics.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Data
@Entity

public class Reading {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime date;
    private Double value;
    private String fastingDetail;

    @ManyToOne
    @JoinColumn(name = "username", nullable = false)
    @JsonIgnore // Prevents infinite loop in JSON serialization
    private AppUser appUser;

    /*
    purpose of json ignore
    Avoid Infinite Recursion in Bidirectional Relationships

    When you have a @OneToMany ↔ @ManyToOne relationship, serializing both sides can cause an infinite loop.
    If you return a User object, it will try to serialize readings,
    Each Reading will then serialize its User,
    And this repeats forever, causing a StackOverflowError
     */
}
