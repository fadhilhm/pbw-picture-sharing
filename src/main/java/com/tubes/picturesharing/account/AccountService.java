package com.tubes.picturesharing.account;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.file.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.List;

@Service
public class AccountService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private FileService fileService;

    public Account register(Account newAccount) {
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

    public Account login(String username, String password) {
        Account resultAccount = accountRepository.findByUsername(username).orElse(null);

        if (resultAccount == null) return null;

        boolean passwordEquals = passwordEncoder
                .matches(password, resultAccount.getPassword());

        return  passwordEquals ? resultAccount : null ;
    }

    public int update(Account oldAccount, Account updatedAccount, MultipartFile image) {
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

    public PageResult<Account> getUsers(String query, int page, int limit) {
        int totalItems = accountRepository.count(query);
        PageResult<Account> pageResult = PageResult.of(page, limit, totalItems);

        List<Account> accounts = accountRepository.find(query, pageResult.getLimit(), pageResult.getOffset());
        return pageResult.withContent(accounts);
    }

    public String toggleAccountStatus(int targetAccountId) {
        Account target = accountRepository.findById(targetAccountId).orElse(null);
        if (target == null) return "Account not found";

        // If currently inactive, make sure username wasn't claimed while not active
        if ( !target.isActive()) {
            if (isUsernameTaken(target.getUsername())) return "Username '" + target.getUsername() + "' is now taken by another active account.";
            if (isEmailTaken(target.getEmail())) return "Email '" + target.getEmail() + "' is now used by another active account.";
        }

        target.setActive(!target.isActive());
        accountRepository.update(target);
        return null;
    }
}
