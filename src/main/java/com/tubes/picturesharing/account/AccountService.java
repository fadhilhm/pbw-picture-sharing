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

    public Account registerUserAccount(Account newAccount) {
        newAccount.setRole("user");
        newAccount.setPassword(
                passwordEncoder.encode(newAccount.getPassword())
        );

        accountRepository.save(newAccount);

        return newAccount;
    }

    public Account loginUserAccount(String username, String password) {
        Account resultAccount = accountRepository.findByExactUsername(username).orElse(null);

        if (resultAccount == null) return null;

        boolean passwordEquals = passwordEncoder
                .matches(password, resultAccount.getPassword());

        return  passwordEquals ? resultAccount : null ;
    }
}
