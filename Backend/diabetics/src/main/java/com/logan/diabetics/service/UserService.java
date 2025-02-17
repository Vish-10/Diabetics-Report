package com.logan.diabetics.service;

import com.logan.diabetics.dao.UserDao;
import com.logan.diabetics.model.AppUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserDao userDao;

    public ResponseEntity<Boolean> addUser(AppUser newUser) {
        try{
            userDao.save(newUser);
            return new ResponseEntity<>(true, HttpStatus.OK);
        }
        catch(Exception e){
            System.out.println(newUser.getUsername());
            System.out.println(newUser.getPassword());
            return new ResponseEntity<>(false, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<Boolean> login(AppUser curUser) {
        try{
            Optional<AppUser> userOptional = userDao.findByUsername(curUser.getUsername());
            if(userOptional.isPresent()){
                AppUser dbUser = userOptional.get();
                return new ResponseEntity<>(dbUser.getPassword().equals(curUser.getPassword()), HttpStatus.OK);
            }
            return new ResponseEntity<>(false, HttpStatus.BAD_REQUEST);
        }
        catch(Exception e){
            return new ResponseEntity<>(false, HttpStatus.BAD_REQUEST);
        }
    }
}
