package com.SBA301.teauton.security;

import com.SBA301.teauton.entity.Account;
import com.SBA301.teauton.entity.User;
import com.SBA301.teauton.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailService implements UserDetailsService {
    private final AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account = accountRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        User user = account.getUser();
        if (user == null) {
            throw new UsernameNotFoundException("No user associated with this account");
        }

        return new UserDetail(account, user);
    }
}
