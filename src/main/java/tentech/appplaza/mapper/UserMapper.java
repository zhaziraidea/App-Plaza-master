package tentech.appplaza.mapper;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import tentech.appplaza.entity.User;
import tentech.appplaza.model.dto.UserRequest;
import tentech.appplaza.model.dto.UserResponse;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
public class UserMapper {
    private final RoleMapper roleMapper;

    public UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .createDate(user.getCreateDate())
                .status(user.getStatus())
                .build();
    }

    public User mapToEntity(UserRequest userRequest) {
        User user = new User();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        user.setStatus(userRequest.getStatus());
//        user.setPassword(userRequest.getPassword());
        user.setCreateDate(LocalDate.now());
        return user;
    }

    public List<UserResponse> mapToList(List<User> users) {
        List<UserResponse> userResponses = new ArrayList<>();
        for (User user : users) {
            userResponses.add(mapToResponse(user));
        }
        return userResponses;
    }
}
