package com.example.bankzy.service.user;

import com.example.bankzy.domain.user.User;
import com.example.bankzy.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class UserCreateAccountServiceImpl implements UserCreateAccountService {

    private final UserRepository userRepository;

    public UserCreateAccountServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    @Override
    public User createNewUser(User user){
        return userRepository.save(user);
    }
}
