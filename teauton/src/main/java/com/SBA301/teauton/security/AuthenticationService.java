package com.SBA301.teauton.security;

import com.SBA301.teauton.dto.request.LoginRequest;
import com.SBA301.teauton.dto.request.RegisterRequest;
import com.SBA301.teauton.entity.Account;
import com.SBA301.teauton.entity.User;
import com.SBA301.teauton.entity.constrants.AccountStatus;
import com.SBA301.teauton.entity.constrants.UserRole;
import com.SBA301.teauton.entity.constrants.UserStatus;
import com.SBA301.teauton.repository.AccountRepository;
import com.SBA301.teauton.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.SBA301.teauton.dto.response.AuthenticationResponse;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserDetailService userDetailsService;

    @Transactional
    public AuthenticationResponse register(RegisterRequest request) {
        if (accountRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Account account = Account.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .status(AccountStatus.ACTIVE)
                .build();

        User newUser = User.builder()
                .account(account)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .role(request.getRole() != null ? request.getRole() : UserRole.TEACHER)
                .status(UserStatus.ACTIVE)
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .build();
        account.setUser(newUser);

        account = accountRepository.save(account);
        newUser = userRepository.save(newUser);

        UserDetail userDetails = (UserDetail) userDetailsService.loadUserByUsername(account.getUsername());

        String jwtToken = jwtService.generateToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        User user = userDetails.getUser();

        if (user == null || !user.equals(newUser)) {
            throw new RuntimeException("Created user is not the same as loaded user");
        }

        return AuthenticationResponse.builder()
                .accessToken(jwtToken)
                .refreshToken(refreshToken)
                .userInfo(AuthenticationResponse.UserInfo.builder()
                        .id(user.getId())
                        .username(userDetails.getUsername())
                        .email(user.getEmail())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                        .role(user.getRole().name())
                        .build())
                .build();
    }

    public AuthenticationResponse authenticate(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetail userDetails = (UserDetail) userDetailsService.loadUserByUsername(request.getUsername());

        String jwtToken = jwtService.generateToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        User user = userDetails.getUser();

        return AuthenticationResponse.builder()
                .accessToken(jwtToken)
                .refreshToken(refreshToken)
                .userInfo(
                        AuthenticationResponse.UserInfo.builder()
                                .id(user.getId())
                                .username(userDetails.getUsername())
                                .email(user.getEmail())
                                .firstName(user.getFirstName())
                                .lastName(user.getLastName())
                                .role(user.getRole().name())
                                .build()
                )
                .build();


    }

    @Transactional
    public AuthenticationResponse refreshToken(String refreshToken) {
        final String username = jwtService.extractUsername(refreshToken);

        if (username == null) {
            throw new RuntimeException("Invalid refresh token");
        }

        UserDetail userDetails = (UserDetail) userDetailsService.loadUserByUsername(username);

        if (!jwtService.isTokenValid(refreshToken, userDetails)) {
            throw new RuntimeException("Invalid or expired refresh token");
        }

        var accessToken = jwtService.generateToken(userDetails);
        var newRefreshToken = jwtService.generateRefreshToken(userDetails);

        User user = userDetails.getUser();

        return AuthenticationResponse.builder()
                .accessToken(accessToken)
                .refreshToken(newRefreshToken)
                .userInfo(AuthenticationResponse.UserInfo.builder()
                        .id(user.getId())
                        .username(userDetails.getUsername())
                        .email(user.getEmail())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                        .role(user.getRole().name())
                        .build())
                .build();
    }
}
