package com.example.demo.backend.services;


import com.example.demo.backend.Dto.UserDTO;
import com.example.demo.backend.ExceptionPersonnalises.RessourceNotFoundException;
import com.example.demo.backend.models.Categorie;
import com.example.demo.backend.models.Role;
import com.example.demo.backend.models.User;
import com.example.demo.backend.repositories.RoleRepository;
import com.example.demo.backend.repositories.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;


    public UserService(UserRepository repo) {
        this.userRepository = repo;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User save(UserDTO userDTO) {
        ModelMapper modelMapper = new ModelMapper();
        User user = modelMapper.map(userDTO, User.class);
        user.setId(null);
        // Sécurité : on s'assure de ne pas écraser un utilisateur existant
        // Chargement de la catégorie
        Role role = roleRepository.findById(userDTO.getRoleId())
                .orElseThrow(() -> new RessourceNotFoundException("Rôle avec ID " + userDTO.getRoleId() + " non trouvé"));
        user.setRole(role);

        return userRepository.save(user);
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RessourceNotFoundException("Utilisateur avec ID " + id + " non trouvé pour suppression");
        }
        userRepository.deleteById(id);
    }


    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RessourceNotFoundException("Utilisateur avec ID " + id + " non trouvé"));
    }

    //put
    public User update(Long id, UserDTO userDTO) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RessourceNotFoundException("Utilisateur avec ID " + id + " non trouvé"));

        existingUser.setUsername(userDTO.getUsername());
        existingUser.setEmail(userDTO.getEmail());
        existingUser.setPassword(userDTO.getPassword());

        Role role = roleRepository.findById(userDTO.getRoleId())
                .orElseThrow(() -> new RessourceNotFoundException("Rôle avec ID " + userDTO.getRoleId() + " non trouvé"));
        existingUser.setRole(role);

        return userRepository.save(existingUser);
    }




}
