package com.example.bankzy.service.user;

import com.example.bankzy.domain.user.User;
import jakarta.transaction.Transactional;

public interface UserCreateAccountService {
    @Transactional
    User createNewUser(User user);
}
