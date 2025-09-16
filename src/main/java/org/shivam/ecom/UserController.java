package org.shivam.ecom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private  UserService userService;
    private Long nextId=1L;

//    @GetMapping("/api/users")
    //@RequestMapping(value = "/api/users",method = RequestMethod.GET)
    @GetMapping
    public ResponseEntity<List<User>> getUsers() {
        return new ResponseEntity<>(userService.fetchAllUsers(),HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> addUser(@RequestBody User user) {
        user.setId(nextId++);
        userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("User created");
    }
    @GetMapping("/{id}")
    public ResponseEntity<User>  getUserById(@PathVariable Long id) {
//        User user=userService.getUserById(id);
//        if(user==null) {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//        return ResponseEntity.ok(user);
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());

    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {

        boolean updated=userService.updateUser(id,updatedUser);
        if(updated) {
            return ResponseEntity.ok(updatedUser);
        }
        return ResponseEntity.notFound().build();
    }
}
