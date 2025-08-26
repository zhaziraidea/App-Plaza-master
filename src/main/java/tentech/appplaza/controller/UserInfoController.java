package tentech.appplaza.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tentech.appplaza.model.dto.UserInfoRequest;
import tentech.appplaza.model.dto.UserInfoResponse;
import tentech.appplaza.service.UserInfoService;

import java.util.List;

@Tag(name = "This is user info controller")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/userInfo")
public class UserInfoController {

    private final UserInfoService userInfoService;

    @Operation(summary = "This is save method for userinfo", description = "save and return users info")
    @PostMapping("/save")
    UserInfoResponse save(@RequestBody UserInfoRequest userInfoRequest){
        return userInfoService.saveUserInfo(userInfoRequest);
    }

    @Operation(summary = "find by id users info")
    @GetMapping("/findById/{id}")
    public UserInfoResponse findById(@PathVariable("id") Long id){
        return userInfoService.findById(id);
    }

    @GetMapping("/findAll")
    public List<UserInfoResponse> findAll(){
        return userInfoService.findAll();
    }

    @DeleteMapping("/deleteById/{id}")
    public String deleteById(@PathVariable("id") Long id){
        userInfoService.deleteById(id);
        return "User info by id \" + id + \" successfully deleted";
    }
}
