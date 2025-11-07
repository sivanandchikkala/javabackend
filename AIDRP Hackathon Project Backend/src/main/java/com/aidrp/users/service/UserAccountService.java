package com.aidrp.users.service;

import com.aidrp.users.model.Role;
import com.aidrp.users.model.UserAccount;
import com.aidrp.users.repo.UserAccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserAccountService {
    private final UserAccountRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserAccountService(UserAccountRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserAccount register(String username, String rawPassword, Role role) {
        if (repository.existsByUsername(username)) throw new IllegalArgumentException("Username already exists");
        UserAccount user = new UserAccount();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role == null ? Role.VIEWER : role);
        return repository.save(user);
    }

    public List<UserAccount> list() { return repository.findAll(); }
}




