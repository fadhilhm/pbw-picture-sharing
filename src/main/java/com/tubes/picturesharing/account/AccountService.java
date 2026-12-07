package com.tubes.picturesharing.account;

import com.tubes.picturesharing.file.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AccountService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private FileService fileService;

    public Account registerUserAccount(Account newAccount) {
        boolean isDuplicate = isEmailTaken(newAccount.getEmail())
                            || isUsernameTaken(newAccount.getUsername());

        if (isDuplicate) return null;

        newAccount.setPassword(passwordEncoder.encode(newAccount.getPassword()));
        newAccount.setActive(true);
        newAccount.setRole("user");
        newAccount.setCreatedAt(Instant.now());
        newAccount.setUrlPfp("/images/profiles/default.png");

        accountRepository.save(newAccount);

        return newAccount;
    }

    public Account loginUserAccount(String username, String password) {
        Account resultAccount = accountRepository.findByUsername(username).orElse(null);

        if (resultAccount == null) return null;

        boolean passwordEquals = passwordEncoder
                .matches(password, resultAccount.getPassword());

        return  passwordEquals ? resultAccount : null ;
    }

    public int updateAccount(Account oldAccount, Account updatedAccount, MultipartFile image) {
        boolean isDuplicate = false;

        if (!oldAccount.getEmail().equals(updatedAccount.getEmail()))
            isDuplicate = isEmailTaken(updatedAccount.getEmail());
        if (!oldAccount.getUsername().equals(updatedAccount.getUsername()))
            isDuplicate = isDuplicate | isUsernameTaken(updatedAccount.getUsername());
        if (isDuplicate)
            return 0;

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

    public boolean isUsernameTaken(String username) {
        Account account = accountRepository.findByUsername(username).orElse(null);

        return account != null;
    }

    public boolean isEmailTaken(String email) {
        Account account = accountRepository.findByEmail(email).orElse(null);

        return account != null;
    }

    public List<Account> getALlUsers() {
        return accountRepository.findAll();
    }

    public List<Account> getUsersLikeName(String query) {
        if (query == null || query.isBlank()) return getALlUsers();

        Map<Integer, Account> uniqueAccounts = new HashMap<>();

        List<Account> accountsByUsername = accountRepository.findLikeUsername(query);
        List<Account> accountsByName = accountRepository.findLikeName(query);

        for (Account acc : accountsByUsername) {
            uniqueAccounts.putIfAbsent(acc.getId(), acc);
        }

        for (Account acc : accountsByName) {
            uniqueAccounts.putIfAbsent(acc.getId(), acc);
        }

        return new ArrayList<>(uniqueAccounts.values());
    }
}
