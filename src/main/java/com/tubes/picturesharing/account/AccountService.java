package com.tubes.picturesharing.account;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.file.FileService;
import com.tubes.picturesharing.post.Post;
import com.tubes.picturesharing.post.PostRepository;
import com.tubes.picturesharing.post.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

@Service
public class AccountService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private FileService fileService;
    @Autowired
    private PostService postService;

    public Account register(Account newAccount, String role) {
        boolean isDuplicate = isEmailTaken(newAccount.getEmail())
                            || isUsernameTaken(newAccount.getUsername());

        if (isDuplicate) return null;

        newAccount.setPassword(passwordEncoder.encode(newAccount.getPassword()));
        newAccount.setActive(true);
        newAccount.setRole(role);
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

    public int delete(int id) {
        // delete pfp
        Account target = findById(id);
        fileService.deleteImage(target.getUrlPfp());

        // delete posts
        List<Post> targetPosts = postRepository.findByAccountId(id);
        for (Post p : targetPosts) postService.deletePost(p);

        return accountRepository.deleteById(id);
    }

    public void validateRegistration(Account account, String confirmPassword, BindingResult result) {
        if (!Objects.equals(account.getPassword(), confirmPassword)) {
            result.rejectValue("password", "error.account", "Passwords do not match");
        }
        if (isUsernameTaken(account.getUsername())) {
            result.rejectValue("username", "error.account", "Username is already taken");
        }
        if (isEmailTaken(account.getEmail())) {
            result.rejectValue("email", "error.account", "Email is already taken");
        }
    }

    public void validateUpdate(Account oldAccount, Account newAccount, String confirmPassword, BindingResult result) {
        if (newAccount.getUsername() == null || newAccount.getUsername().isBlank()) {
            result.rejectValue("username", "error.account", "Username is required");
        } else if (!oldAccount.getUsername().equalsIgnoreCase(newAccount.getUsername())
                && isUsernameTaken(newAccount.getUsername())) {
            result.rejectValue("username", "error.account", "Username is already taken");
        }

        if (newAccount.getEmail() == null || newAccount.getEmail().isBlank()) {
            result.rejectValue("email", "error.account", "Email is required");
        } else if (!oldAccount.getEmail().equalsIgnoreCase(newAccount.getEmail())
                && isEmailTaken(newAccount.getEmail())) {
            result.rejectValue("email", "error.account", "Email is already taken");
        }

        if (newAccount.getName() == null || newAccount.getName().isBlank()) {
            result.rejectValue("name", "error.account", "Name is required");
        }

        String newPassword = newAccount.getPassword().trim();
        if (!newPassword.isBlank() && newPassword.length() < 8) {
            result.rejectValue("password", "error.account", "Password must be at least 8 characters");
        }

        if (!newPassword.isBlank() && !newPassword.equals(confirmPassword)) {
            result.rejectValue("password", "error.account", "Passwords do not match");
        }
    }

    public boolean isUsernameTaken(String username) {
        Account account = accountRepository.findByUsername(username).orElse(null);

        return account != null;
    }

    public boolean isEmailTaken(String email) {
        Account account = accountRepository.findByEmail(email).orElse(null);

        return account != null;
    }

    public Account findById(int id) {
        return accountRepository.findById(id).orElse(null);
    }

    public PageResult<Account> findUsers(String query, int page, int limit) {
        int totalItems = accountRepository.countWithRole(query, "user");
        PageResult<Account> pageResult = PageResult.of(page, limit, totalItems);

        List<Account> accounts = accountRepository.findByRole(query, "user", pageResult.getLimit(), pageResult.getOffset());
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

    public AccountStatistic findUserStatistics(int id) {
        return accountRepository.findStatisticById(id);
    }
}
