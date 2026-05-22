package org.example;

@LogExecution("User service call")
public class UserService {

    @LogExecution(value = "Create user", logParams = true, logResult = true)
    public User createUser(String username, String email) {
        System.out.println("Creating user: " + username);
        return new User(username, email);
    }

    @LogExecution(logParams = false)
    public User findUserById(Long id) {
        return new User("test", "test@email.com");
    }
}