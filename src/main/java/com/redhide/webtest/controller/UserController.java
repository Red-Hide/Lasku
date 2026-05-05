package com.redhide.webtest.controller;

import com.redhide.webtest.models.User;
import com.redhide.webtest.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("{id}")
    public ResponseEntity<User> get(@PathVariable String id) {
        return ResponseEntity.ok(userService.findById(Long.parseLong(id)));
    }

    @PostMapping("")
    public ResponseEntity<User> create(@RequestParam String name) {
        User newUser = userService.add(name);
        return ResponseEntity.ok(newUser);
    }

    @DeleteMapping("{id}/delete")
    public ResponseEntity<Boolean> delete(@PathVariable String id) {
        userService.delete(Long.parseLong(id));
        return ResponseEntity.ok(true);
    }
}