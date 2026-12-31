package com.deekshith.journal.controller;

import com.deekshith.journal.apiresponse.WeatherReponse;
import com.deekshith.journal.entity.User;
import com.deekshith.journal.service.UserService;
import com.deekshith.journal.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userSerivce;

    @Autowired
    private WeatherService weatherService;


    // Put -- to update user
    @PutMapping("/update-user")
    public ResponseEntity<?> updateUser(@RequestBody User user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userInDb = userSerivce.findByUserName(userName);
        userInDb.setUserName(user.getUserName());
        userInDb.setPassword(user.getPassword());
        userSerivce.saveNewUser(userInDb);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // Get -- external api
    @GetMapping("/greet")
    public ResponseEntity<?> greetings() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        WeatherReponse weatherResponse = weatherService.getWeather("Mumbai");
        String greeting = weatherResponse != null ? " , Weather feels like " + weatherResponse.getCurrent().getFeelslike() : "";
        return new ResponseEntity<>("Hi " + userName + greeting, HttpStatus.OK);
    }

}
