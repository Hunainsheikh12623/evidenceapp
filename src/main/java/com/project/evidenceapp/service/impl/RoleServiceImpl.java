package com.project.evidenceapp.service.impl;


import com.project.evidenceapp.entity.Role;
import com.project.evidenceapp.repository.RoleRepository;
import com.project.evidenceapp.service.RoleService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public Role createRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public Role getRoleById(Integer roleId) {
        return roleRepository.findById(roleId)
                .orElseThrow(() -> new EntityNotFoundException("Role not found with id: " + roleId));
    }

    @Override
    public Role getRoleByName(String roleName) {
        return roleRepository.findByRoleName(roleName)
                .orElseThrow(() -> new EntityNotFoundException("Role not found with name: " + roleName));
    }

    @Override
    public Role updateRole(Integer roleId, Role updatedRole) {
        Role existingRole = getRoleById(roleId);
        existingRole.setRoleName(updatedRole.getRoleName());
        return roleRepository.save(existingRole);
    }

    @Override
    public void deleteRole(Integer roleId) {
        Role existingRole = getRoleById(roleId);
        roleRepository.delete(existingRole);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
    
}
