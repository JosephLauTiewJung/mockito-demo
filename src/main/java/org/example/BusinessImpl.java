package org.example;

import java.util.Arrays;


public class BusinessImpl {
    // dependency on UserRepository
    UserRepository userRepository;
    AccountRepository accountRepository;
    public String doBusiness() {
        return "test";
    }

    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserRepository getUserRepository() {
        return userRepository;
    }

    public int sum(int[] numbers) {
        return Arrays.stream(numbers).sum();
    }

    public String[] getAllUser() {
        return userRepository.getAllUser();
    }

    public String testAccountService() {
        return accountRepository.testAccount();
    }
}
