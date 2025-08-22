package tentech.appplaza.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tentech.appplaza.model.dto.RoleRequest;
import tentech.appplaza.model.dto.RoleResponse;
import tentech.appplaza.service.RoleService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/role")
public class RoleController {

    private final RoleService roleService;

    @PostMapping("/save")
    public RoleResponse save(@RequestBody RoleRequest roleRequest){
        return roleService.saveRole(roleRequest);
    }

}
