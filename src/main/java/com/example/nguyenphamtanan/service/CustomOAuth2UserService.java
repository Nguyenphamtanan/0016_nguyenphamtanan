package com.example.nguyenphamtanan.service;

import com.example.nguyenphamtanan.entity.Role;
import com.example.nguyenphamtanan.entity.Student;
import com.example.nguyenphamtanan.repository.RoleRepository;
import com.example.nguyenphamtanan.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final StudentRepository studentRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oauth2User = new DefaultOAuth2UserService().loadUser(userRequest);

        String email = oauth2User.getAttribute("email");

        if (email == null || email.isBlank()) {
            throw new OAuth2AuthenticationException("Khong lay duoc email tu Google");
        }

        Student student = studentRepository.findByEmail(email).orElseGet(() -> {
            Role studentRole = roleRepository.findByName("STUDENT")
                    .orElseThrow(() -> new RuntimeException("Khong tim thay role STUDENT"));

            Set<Role> roles = new HashSet<>();
            roles.add(studentRole);

            Student newStudent = Student.builder()
                    .username(generateUsername(email))
                    .email(email)
                    .password(passwordEncoder.encode(UUID.randomUUID().toString()))
                    .roles(roles)
                    .build();

            return studentRepository.save(newStudent);
        });

        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
        student.getRoles().forEach(role ->
                authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getName()))
        );

        Map<String, Object> attributes = new HashMap<>(oauth2User.getAttributes());
        attributes.put("appUsername", student.getUsername());

        return new DefaultOAuth2User(authorities, attributes, "email");
    }

    private String generateUsername(String email) {
        String base = email.substring(0, email.indexOf("@"));
        String username = base;
        int count = 1;

        while (studentRepository.existsByUsername(username)) {
            username = base + count;
            count++;
        }

        return username;
    }
}