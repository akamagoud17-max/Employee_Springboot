package com.employee.controller;

import com.employee.dto.AppUserDto;
import com.employee.entity.AppUser;
import com.employee.repository.AppUserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;


@RestController
@RequestMapping("/api/v1/signup")
public class UserController {


    AppUserRepository repo;

    public UserController(AppUserRepository repo) {
        this.repo = repo;

    }

    //http://localhost:8080/api/v1/signup
    @PostMapping
    public ResponseEntity<?> saveCred(@RequestBody AppUserDto dto) {

        Optional<AppUser> checkEmail = repo.findByEmail(dto.getEmail());

        if (checkEmail.isPresent()) {
            return new ResponseEntity<>("Email already existed", HttpStatus.BAD_REQUEST);

        }

        Optional<AppUser> checkUsername = repo.findByUserName(dto.getUserName());

        if (checkUsername.isPresent()) {
            return new ResponseEntity<>("username already existed", HttpStatus.BAD_REQUEST);
        }

        AppUser app = new AppUser();
        app.setUserName(dto.getUserName());
        app.setEmail(dto.getEmail());
        app.setPassword(dto.getPassword());


        AppUser ap = repo.save(app);

        return new ResponseEntity<>(ap, HttpStatus.CREATED);
    }


}

