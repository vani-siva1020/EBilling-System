package org.example.billing.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.example.billing.entity.User;
import org.example.billing.Repository.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    public User saveUser(User user) {
        return repo.save(user);
    }

    public List<User> getUsers() {
        return repo.findAll();
    }
}
