package com.logan.diabetics.service;

import com.logan.diabetics.repository.ReadingRepository;
import com.logan.diabetics.repository.UserRepository;
import com.logan.diabetics.model.AppUser;
import com.logan.diabetics.model.Reading;
import com.logan.diabetics.model.ResponseMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ReadingService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ReadingRepository readingRepository;

    @Autowired
    private ResponseMessage responseMsg;

    public ResponseEntity<ResponseMessage> addUserReading(String username, double curReading, String fastingDetail) {
        try {
            Optional<AppUser> optionalUser = userRepository.findByUsername(username);
            if(optionalUser.isPresent()){
                Reading newReading = new Reading();
                newReading.setAppUser(optionalUser.get());
                newReading.setValue(curReading);
                newReading.setFastingDetail(fastingDetail);
                newReading.setDate(LocalDateTime.now());

                readingRepository.save(newReading);


                responseMsg.setMessage("User reading added");
                responseMsg.setStatus(true);
                return new ResponseEntity<>(responseMsg, HttpStatus.OK);
            }
            else{
                responseMsg.setMessage("User not present");
                responseMsg.setStatus(false);
                return new ResponseEntity<>(responseMsg, HttpStatus.OK);
            }
        } catch (Exception e) {
            responseMsg.setMessage("Something went wrong");
            responseMsg.setStatus(false);
            return new ResponseEntity<>(responseMsg, HttpStatus.BAD_REQUEST);
        }
    }

    public List<Reading> getReadingsByUsername(String username) {
        Optional<AppUser> user = userRepository.findByUsername(username);
        if(user.isPresent()){
            return user.map(u -> readingRepository.findByAppUser(u)).orElse(List.of());
        }
        else{
            return new ArrayList<>();
        }
    }

    public Double calculateHba1c(String username) {
        Optional<AppUser> appUser = userRepository.findByUsername(username);
        if(appUser.isEmpty()){
            throw new RuntimeException("User not found");
        }

        LocalDateTime threeMonthsAgo = LocalDateTime.now().minusMonths(3);

        Double avgGlucose = readingRepository.findAverageGlucoseLevel(appUser.get(), threeMonthsAgo);

        return avgGlucose != null ? (avgGlucose + 46.7) / 28.7 : 0.0;
    }
}
