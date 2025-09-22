package com.elkabani.userregistration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class UserService {


    private final UserRepository userRepository;
    private final NotificationService notificationService;

    @Autowired
    public UserService(UserRepository userRepository, NotificationService notificationService) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }


    public void registerUser(User user) {

        // 1️⃣ Check for duplicate user
        if (userRepository.findByEmail(user.getEmail()) != null) {
            System.out.println("User with email " + user.getEmail() + " is already registered.");
            return;
        }

        userRepository.save(user);


        notificationService.send("Registration successful!", user.getEmail());
    }
}
