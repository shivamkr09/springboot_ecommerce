package org.shivam.ecom;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    public Optional<User> getUserById(Long id) {
        return users.stream().filter(user->user.getId().equals(id)).findFirst();
    }

    public boolean updateUser(Long id, User updatedUser) {
        return users.stream()
                .filter(user->user.getId().equals(id))
                .findFirst()
                .map(existingUser->{
                    existingUser.setEmail(updatedUser.getEmail());
                    existingUser.setFirstName(updatedUser.getFirstName());
                    existingUser.setLastName(updatedUser.getLastName());
                    return true;
                }).orElse(false);
    }
}
