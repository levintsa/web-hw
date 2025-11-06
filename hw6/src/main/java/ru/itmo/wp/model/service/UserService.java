package ru.itmo.wp.model.service;

import com.google.common.base.Strings;
import com.google.common.hash.Hashing;
import ru.itmo.wp.model.domain.User;
import ru.itmo.wp.model.exception.ValidationException;
import ru.itmo.wp.model.repository.UserRepository;
import ru.itmo.wp.model.repository.impl.UserRepositoryImpl;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class UserService {
    private static final String PASSWORD_SALT = "1174f9d7bc21e00e9a5fd0a783a44c9a9f73413c";

    private final UserRepository userRepository = new UserRepositoryImpl();

    public void validateRegistration(User user, String password, String passwordConfirmation) throws ValidationException {

        validateUniqueStringParameter("login", user.getLogin(), "[a-z]+", 8,
                "Login can contain only lowercase Latin letters");
        validateUniqueStringParameter("email", user.getEmail(), "^[^@]+@[^@]+$", 64,
                "Email isn't valid");

        if (Strings.isNullOrEmpty(password)) {
            throw new ValidationException("Password is required");
        }
        if (password.length() < 4) {
            throw new ValidationException("Password can't be shorter than 4 characters");
        }
        if (password.length() > 64) {
            throw new ValidationException("Password can't be longer than 64 characters");
        }

        if (!password.equals(passwordConfirmation)) {
            throw new ValidationException("Passwords aren't equal");
        }
    }

    private void validateUniqueStringParameter(String name, String value,
                                               String regex, long maxLength, String regexExceptionMessage) throws ValidationException {
        if (Strings.isNullOrEmpty(value)) {
            throw new ValidationException(name + " is required");
        }
        if (!value.matches(regex)) {
            throw new ValidationException(regexExceptionMessage);
        }
        if (value.length() > maxLength) {
            throw new ValidationException(name + " can't be longer than" + maxLength + " characters");
        }
        if (userRepository.findByStringParameter(name, value) != null) {
            throw new ValidationException(name + " is already in use");
        }
    }

    public void register(User user, String password) {
        userRepository.save(user, getPasswordSha(password));
    }

    private String getPasswordSha(String password) {
        return Hashing.sha256().hashBytes((PASSWORD_SALT + password).getBytes(StandardCharsets.UTF_8)).toString();
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public long findCount() {
        return userRepository.findCount();
    }

    public User validateEnter(String loginOrEmail, String password) throws ValidationException {
        User user = userRepository.findByParameterAndPasswordSha(loginOrEmail, getPasswordSha(password));
        if (user == null) {
            throw new ValidationException("Invalid login or password");
        }
        return user;
    }

}
