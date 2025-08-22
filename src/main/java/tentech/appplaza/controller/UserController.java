package tentech.appplaza.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tentech.appplaza.model.dto.LoginRequest;
import tentech.appplaza.model.dto.LoginResponse;
import tentech.appplaza.model.dto.UserRequest;
import tentech.appplaza.model.dto.UserResponse;
import tentech.appplaza.service.UserService;

import java.util.List;
@Tag(name = "This user controller")
@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "this is save method", description = "save and return users")
    @PostMapping("/save")
    UserResponse save(@RequestBody UserRequest userRequest){
        return userService.save(userRequest);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest loginRequest){
        return userService.login(loginRequest);
    }

    @GetMapping("/findById/{id}")
    public UserResponse findById(@PathVariable ("id") Long id){
        return userService.findById(id);
    }

    @GetMapping("/findAll")
    public List<UserResponse> findAll(){
        return userService.findAll();
    }

    @DeleteMapping("/deleteById/{id}")
    public String deleteById(@PathVariable ("id") Long id){
        userService.deleteById(id);
        return "User by id " + id + " successfully deleted";
    }

    @GetMapping("/search")
    public List<UserResponse> searchAndPagination(@RequestParam(name = "text", required = false) String text,
                                                  @RequestParam int page,
                                                  @RequestParam int size){
        return userService.searchAndPagination(text, page, size);
    }

    @PutMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestParam String email) {
        return new ResponseEntity<>(userService.forgotPassword(email), HttpStatus.CREATED);
    }

    @PutMapping("/set-password")
    public ResponseEntity<String> setPassword(@RequestParam String email, @RequestParam String resetCode, @RequestParam String newPassword, @RequestParam String confirmPassword) {
        return new ResponseEntity<>(userService.setPassword(email, resetCode, newPassword, confirmPassword), HttpStatus.CREATED);
    }
}
