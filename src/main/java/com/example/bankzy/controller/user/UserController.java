package com.example.bankzy.controller.user;

import com.example.bankzy.domain.user.User;
import com.example.bankzy.service.user.UserCreateAccountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("user")
public class UserController {

    private final UserCreateAccountService userCreateAccountService;

    public UserController(UserCreateAccountService userCreateAccountService) {
        this.userCreateAccountService = userCreateAccountService;
    }

    @GetMapping("create")
    public User createNewUser (@RequestBody User user){
        return userCreateAccountService.createNewUser(user);
    }
}
