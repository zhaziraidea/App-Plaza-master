package tentech.appplaza.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import tentech.appplaza.entity.Role;
import tentech.appplaza.enums.Status;

import java.time.LocalDate;
@Setter
@Getter
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private LocalDate createDate;
    private Status status;
    private RoleResponse role;
}
