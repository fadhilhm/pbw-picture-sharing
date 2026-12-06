package com.tubes.picturesharing.account;

import com.tubes.picturesharing.file.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;

@Service
public class AccountService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private FileService fileService;

    public Account registerUserAccount(Account newAccount) {
        newAccount.setPassword(passwordEncoder.encode(newAccount.getPassword()));
        newAccount.setActive(true);
        newAccount.setRole("user");
        newAccount.setCreatedAt(Instant.now());
        newAccount.setUrlPfp("/images/profiles/default.png");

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

    public int updateAccount(Account oldAccount, Account updatedAccount, MultipartFile image) {
        oldAccount.setEmail(updatedAccount.getEmail());
        oldAccount.setUsername(updatedAccount.getUsername());
        oldAccount.setName(updatedAccount.getName());

        String newPassword = updatedAccount.getPassword();
        if (newPassword != null && !newPassword.isBlank()) {
            oldAccount.setPassword(passwordEncoder.encode(newPassword));
        }

        if (image != null && !image.isEmpty()) {
            fileService.deleteImage(oldAccount.getUrlPfp());
            String newPfpUrl = fileService.saveImage(oldAccount, image, "profiles");
            oldAccount.setUrlPfp(newPfpUrl);
        }

        return accountRepository.update(oldAccount);
    }
}
