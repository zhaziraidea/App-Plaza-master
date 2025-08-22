package tentech.appplaza.mapper;

import org.springframework.stereotype.Component;
import tentech.appplaza.entity.Role;
import tentech.appplaza.entity.User;
import tentech.appplaza.model.dto.LoginResponse;

import java.util.ArrayList;
import java.util.List;

@Component
public class LoginMapper {
    public LoginResponse loginMap(String token, User user){
//       LoginResponse loginResponse = new LoginResponse();
//       loginResponse.setToken(token);
//       loginResponse.setRoleName(roleName);
        List<String> roles = new ArrayList<>();
        for (Role role : user.getRoles()){
            roles.add(role.getRoleName());
        }
       return LoginResponse.builder()
               .token(token)
               .roleName(roles)
               .build();
    }
}
