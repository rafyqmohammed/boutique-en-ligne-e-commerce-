package com.example.demo.backend.services;

import com.example.demo.backend.models.Role;
import com.example.demo.backend.repositories.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {
    @Autowired
    private RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    // 🔹 Ajouter ou mettre à jour un rôle
    public Role saveRole(Role role) {
        return roleRepository.save(role);
    }

    // 🔹 Récupérer un rôle par son ID
    public Role getRoleById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    // 🔹 Récupérer tous les rôles
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    // 🔹 Supprimer un rôle par son ID
    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }

    public void assignRoleToUser(Long userId, Long roleId) {
        // Logic to assign a role to a user
        // This could involve fetching the user and role from their respective repositories
        // and then updating the user's roles.
    }


}
