package com.example.ss13_demo.service.impl;


import com.example.ss13_demo.models.constants.RoleName;
import com.example.ss13_demo.models.dtos.req.RegisterReq;
import com.example.ss13_demo.models.entities.Role;
import com.example.ss13_demo.models.entities.User;
import com.example.ss13_demo.repository.IRoleRepository;
import com.example.ss13_demo.repository.IUserRepository;
import com.example.ss13_demo.service.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceimpl implements IAuthService {
    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final IRoleRepository roleRepository;

    @Override
    public void register(RegisterReq req) {
        Set<Role> roles = new HashSet<>();
        roles.add(roleRepository.findByName(RoleName.ROLE_USER).orElseThrow());
        User user = User.builder().build();
        user.setFullname(req.getFullname());
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRoles(roles);
        user.setEnabled(true);
        userRepository.save(user);
    }
}
