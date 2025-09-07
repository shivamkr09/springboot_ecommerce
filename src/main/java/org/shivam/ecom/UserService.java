package org.shivam.ecom;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    List<User> users = new ArrayList<User>();

    public List<User> fetchAllUsers(){
        return users;
    }

    public List<User> createUser(User user) {
        users.add(user);
        return users;
    }

    public User getUserById(Long id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }
}
