package com.medimart.service;

import com.medimart.dto.AdminDTO;
import com.medimart.dto.CustomerDTO;
import com.medimart.dto.JwtResponse;
import com.medimart.dto.LoginRequest;
import com.medimart.dto.RegisterRequest;
import com.medimart.entity.Admin;
import com.medimart.entity.Customer;
import com.medimart.repository.AdminRepository;
import com.medimart.repository.CustomerRepository;
import com.medimart.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final CustomerRepository customerRepository;
    private final AdminRepository adminRepository;
    private final CustomerService customerService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public JwtResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getLoginId(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        String identifier = loginRequest.getLoginId();
        Optional<Admin> adminOpt = adminRepository.findAdminByLoginId(identifier);
        if (adminOpt.isEmpty()) adminOpt = adminRepository.findAdminByEmail(identifier);
        
        if (adminOpt.isPresent()) {
            Admin admin = adminOpt.get();
            return JwtResponse.builder()
                    .token(jwt)
                    .id(admin.getId())
                    .loginId(admin.getALoginId())
                    .fullName(admin.getAFullname())
                    .role("ADMIN")
                    .build();
        }

        Customer customer = customerRepository.findCustomerByLoginId(identifier)
                .orElseGet(() -> customerRepository.findCustomerByEmail(identifier)
                .orElseThrow(() -> new RuntimeException("Error: User not found.")));

        return JwtResponse.builder()
                .token(jwt)
                .id(customer.getId())
                .loginId(customer.getCLoginId())
                .fullName(customer.getCFullname())
                .role("USER")
                .build();
    }

    public CustomerDTO register(RegisterRequest registerRequest) {
        return customerService.register(registerRequest);
    }
}
