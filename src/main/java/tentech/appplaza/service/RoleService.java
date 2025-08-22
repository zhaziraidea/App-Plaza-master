package tentech.appplaza.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tentech.appplaza.entity.Role;
import tentech.appplaza.mapper.RoleMapper;
import tentech.appplaza.model.dto.RoleRequest;
import tentech.appplaza.model.dto.RoleResponse;
import tentech.appplaza.repository.RoleRepository;


@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;
//    @PersistenceContext
//    private EntityManager entityManager;

    public RoleResponse saveRole(RoleRequest roleRequest) {
        Role role = roleMapper.mapToEntity(roleRequest);
        roleRepository.save(role);
        System.out.println(role.getRoleName()+"rollsave");
        return roleMapper.mapToResponse(role);
    }


//
//    public Role findByName(String roleName){
//        return entityManager.createQuery("select r from Role r where  r.roleName=:roleName", Role.class)
//                .setParameter("roleName",roleName).getSingleResult();
//    }
}
