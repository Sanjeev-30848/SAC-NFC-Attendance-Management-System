package com.klef.attendance.initializer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.klef.attendance.role.entity.Role;
import com.klef.attendance.user.entity.User;
import com.klef.attendance.user.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner 
{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        createUser(
                "Super Administrator",
                "superadmin",
                "super123",
                Role.SUPER_ADMIN);

        createUser(
                "Club Administrator",
                "clubadmin",
                "club123",
                Role.CLUB_ADMIN);

        createUser(
                "Event Administrator",
                "eventadmin",
                "event123",
                Role.EVENT_ADMIN);

    }

    private void createUser(String name,
                            String username,
                            String password,
                            Role role) {

        if (!userRepository.existsByUsername(username)) {

            User user = new User();

            user.setFullName(name);
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(password));
            user.setRole(role);

            userRepository.save(user);

            System.out.println(username + " created.");

        }

    }

}