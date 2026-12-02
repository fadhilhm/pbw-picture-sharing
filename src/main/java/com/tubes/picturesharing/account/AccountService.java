package com.tubes.picturesharing.account;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    AccountRepository accountRepository;

    public Account registerUserAccount(String username, String name, String email, String rawPassword, String confirmPassword) {
        Account newAccount = new Account();
        newAccount.setUsername(username);
        newAccount.setName(name);
        newAccount.setEmail(email);
        newAccount.setPassword(passwordEncoder.encode(rawPassword));
        newAccount.setRole("user");

        accountRepository.save(newAccount);

        return newAccount;
    }
}
