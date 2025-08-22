package tentech.appplaza.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tentech.appplaza.entity.Role;
import tentech.appplaza.entity.User;
import tentech.appplaza.exception.IncorrectCodeException;
import tentech.appplaza.mapper.UserMapper;
import tentech.appplaza.model.dto.*;
import tentech.appplaza.repository.RoleRepository;
import tentech.appplaza.repository.UserRepository;
import tentech.appplaza.mapper.LoginMapper;
import tentech.appplaza.security.jwt.JwtUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final LoginMapper loginMapper;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;
    private final JavaMailSender javaMailSender;


    public UserResponse save(UserRequest userRequest) {
        User user = userMapper.mapToEntity(userRequest);
        if (user.getName().length() < 2 || !user.getEmail().contains("@")) {
            throw new RuntimeException("user name must be contains 2 or more symbols and e mail contains @");
        }

        List<Role> roles = new ArrayList<>();
        if (findAll().isEmpty()) {
            Role adminRole = roleRepository.findByName("ADMIN");
            if (adminRole == null) {
                adminRole = new Role("ADMIN");
            }
            user.setRoles(Collections.singletonList(adminRole));
            adminRole.getUsers().add(user);
            roles.add(adminRole);
        } else {
            Role userRole = roleRepository.findByName("USER");
            if (userRole == null) {
                userRole = new Role("USER");
            }
            user.setRoles(Collections.singletonList(userRole));
            userRole.getUsers().add(user);
            roles.add(userRole);
        }
        user.setRoles(roles);
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        userRepository.save(user);
        return userMapper.mapToResponse(user);
    }


    public LoginResponse login(LoginRequest loginRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
        User user = userRepository.findByEmail(loginRequest.getEmail());
        String jwt = jwtUtil.generateToken(user);
        return loginMapper.loginMap(jwt, user);
    }

    public void sendSetPasswordEmail(String email) throws MessagingException {
        User user = userRepository.findByEmail(email);
//                .orElseThrow(() -> new NotFoundExcepption("User with: " + email + " not found !"));
        String strCode = String.valueOf(user.getResetCode());
        userRepository.save(user);
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage);
        mimeMessageHelper.setTo(email);
        mimeMessageHelper.setSubject("Set Password");
        mimeMessageHelper.setText("Your reset code: " + strCode);
        javaMailSender.send(mimeMessage);
    }

    public String forgotPassword(String email) {
        User user = userRepository.findByEmail(email);
//                .orElseThrow(() -> new NotFoundExcepption("User with: "+email+" not found !"));
        Random random = new Random();
        Long resetCod = random.nextLong(10000000);
        user.setResetCode(String.valueOf(resetCod));
        userRepository.save(user);
        try {
            sendSetPasswordEmail(email);
        } catch (MessagingException e) {
            throw new RuntimeException("User with: "+email+" not found !");
        }
        return "Please check your email to set new password to your account";
    }

    public String setPassword(String email, String resetCode, String newPassword, String confirmPassword) {
        User user = userRepository.findByEmail(email);
//                .orElseThrow(() -> new RuntimeException("User with: "+email+" not found !"));
        if (user.getResetCode().equals(resetCode)) {
            if (newPassword.equals(confirmPassword)) {
                user.setPassword(passwordEncoder.encode(newPassword));
            } else {
                throw new IncorrectCodeException("The password does not match !");
            }
        } else {
            throw new IncorrectCodeException("The code does not match");
        }
        userRepository.save(user);
        return "New password set successfully login with this password";
    }


    public UserResponse findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));
        return userMapper.mapToResponse(user);
    }


    public List<UserResponse> findAll() {
        List<User> users = userRepository.findAll();
        return userMapper.mapToList(users);
    }

    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }


    public List<UserResponse> searchAndPagination(String text, int page, int size) {
        String name = text == null ? "" : text;
        Pageable pageable = PageRequest.of(page - 1, size);
        List<User> users = userRepository.searchAndPagination(name.toUpperCase(), pageable);
        List<UserResponse> responses = new ArrayList<>();
        for (User user : users) {
            responses.add(userMapper.mapToResponse(user));
        }
        return responses;
    }
}
