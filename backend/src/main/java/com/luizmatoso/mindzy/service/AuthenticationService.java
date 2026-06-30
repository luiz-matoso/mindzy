package com.luizmatoso.mindzy.service;

import com.luizmatoso.mindzy.dto.LoginUserDTO;
import com.luizmatoso.mindzy.dto.RegisterUserDTO;
import com.luizmatoso.mindzy.dto.VerifyUserDTO;
import com.luizmatoso.mindzy.model.User;
import com.luizmatoso.mindzy.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public User signup(RegisterUserDTO input){
        User user = new User(input.getUsername(), input.getEmail(), passwordEncoder.encode(input.getPassword()));
        user.setEnabled(true);
        return userRepository.save(user);
    }

    public User authenticate(LoginUserDTO input){
        User user = userRepository.findByEmail(input.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario nao encontrado."));

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(input.getEmail(), input.getPassword())
        );
        return user;
    }

    public void verifyUser(VerifyUserDTO input){
        throw new UnsupportedOperationException("Verificacao por email desabilitada no modo local.");
    }

    public void resendVerificationCode(String email){
        throw new UnsupportedOperationException("Verificacao por email desabilitada no modo local.");
    }
}
