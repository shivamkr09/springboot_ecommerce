package org.shivam.ecom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    private  UserService userService;
    private Long nextId=1L;

    @GetMapping("/api/users")
    public List<User> getUsers() {
        return userService.fetchAllUsers();
    }

    @PostMapping("/api/users")
    public String addUser(@RequestBody User user) {
        user.setId(nextId++);
        userService.createUser(user);
        return "success";
    }
    @GetMapping("/api/users/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);

    }
}
