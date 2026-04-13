package com.project.evidenceapp.service;

import com.project.evidenceapp.entity.Role;

import java.util.List;
import org.springframework.stereotype.Service;


@Service
public interface RoleService {
    Role createRole(Role role);
    Role getRoleById(Integer roleId);
    Role getRoleByName(String roleName);
    Role updateRole(Integer roleId, Role role);
    void deleteRole(Integer roleId);
    List<Role> getAllRoles();

}
