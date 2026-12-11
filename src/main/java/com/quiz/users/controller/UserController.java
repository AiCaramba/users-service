package com.quiz.users.controller;
import com.quiz.users.model.UserModel;
import com.quiz.users.repository.UsersRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RequestMapping("api/v1")
@RestController
public class UserController {
    private final UsersRepository usersRepository;

    public UserController(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @GetMapping("user")
    public ResponseEntity<Object> get(@RequestParam String id) {
        try {
            Optional<UserModel> user = this.usersRepository.findById(id);
            if (user.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(user);
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @PutMapping("user")
    public ResponseEntity<Object> create(@RequestBody UserModel body) {
        try {
            UserModel user = this.usersRepository.save(body);
            return ResponseEntity.ok(user);
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @PostMapping("user")
    public ResponseEntity<Object> update(@RequestBody UserModel body) {
        try {
            Optional<UserModel> optionalUser = this.usersRepository.findById(body.id);
            if (optionalUser.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            UserModel user = optionalUser.get();
            user.name = body.name;
            user.email = body.email;

            UserModel updatedUser = this.usersRepository.save(user);

            return ResponseEntity.ok(updatedUser);
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }
}