package tentech.appplaza.mapper;

import org.springframework.stereotype.Component;
import tentech.appplaza.entity.Role;
import tentech.appplaza.model.dto.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class RoleMapper {
    public RoleResponse mapToResponse(Role role){
        return RoleResponse.builder()
                .roleName(role.getRoleName())
                .build();
    }

    public List<RoleResponse> mapToList(List<Role> roles){
        List<RoleResponse> responses = new ArrayList<>();
        for (Role role : roles){
            responses.add(mapToResponse(role));
        }
        return responses;
    }

    public Role mapToEntity(RoleRequest roleRequest) {
        Role role = new Role();
        role.setRoleName(roleRequest.getRoleName());
        return role;
    }
}
