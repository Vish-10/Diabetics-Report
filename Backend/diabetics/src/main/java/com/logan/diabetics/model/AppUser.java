package com.logan.diabetics.model;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Entity
@Data
public class AppUser {

    @Id
    private String username;
    private String password;
    private String contactNumber;

    /*
    mappedBy = "appUser" → Tells Hibernate that the user field in Reading is the owner of the relationship.
    cascade = CascadeType.ALL → Ensures that when a User is deleted, their Reading entries are also deleted.
    orphanRemoval = true → Automatically removes readings if removed from the list.
     */
    @OneToMany(mappedBy = "appUser", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reading> readings;
}
