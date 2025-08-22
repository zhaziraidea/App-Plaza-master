package tentech.appplaza.model.dto;

import lombok.Getter;
import lombok.Setter;
import tentech.appplaza.entity.Role;
import tentech.appplaza.enums.Status;

@Setter
@Getter
public class UserRequest {
    private String name;
    private String email;
    private String password;
    private int resetCode;
    private Status status;
    private Role role;
}
