package com.example.gradetracker.service;

import com.example.gradetracker.model.User;
import com.example.gradetracker.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCrypt;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }

    public Optional<User> findByUsername(String username){ return repo.findByUsername(username); }
    public User save(User u){ return repo.save(u); }

    public User createStudentAccount(String username, String rawPassword, String studentId){
        User u = new User();
        u.setUsername(username);
        u.setPasswordHash(BCrypt.hashpw(rawPassword, BCrypt.gensalt()));
        u.setRole("STUDENT");
        u.setStudentId(studentId);
        return repo.save(u);
    }

    public User createTeacherAccount(String username, String rawPassword){
        User u = new User();
        u.setUsername(username);
        u.setPasswordHash(BCrypt.hashpw(rawPassword, BCrypt.gensalt()));
        u.setRole("TEACHER");
        return repo.save(u);
    }

    public boolean checkPassword(User user, String rawPassword){
        return BCrypt.checkpw(rawPassword, user.getPasswordHash());
    }
}
