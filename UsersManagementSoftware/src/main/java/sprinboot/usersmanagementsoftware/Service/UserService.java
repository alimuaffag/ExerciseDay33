package sprinboot.usersmanagementsoftware.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sprinboot.usersmanagementsoftware.API.ApiException;
import sprinboot.usersmanagementsoftware.Model.User;
import sprinboot.usersmanagementsoftware.Repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }


    public void updateUser(Integer id, User user) {
        User oldUser = userRepository.findUsersById(id);
        if (oldUser == null) {
            throw new ApiException("Cannot find user with selected ID");
        }

        oldUser.setName(user.getName());
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setAge(user.getAge());
        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id) {
        User user = userRepository.findUsersById(id);
        if (user == null) {
            throw new ApiException("Cannot find user with selected ID");
        }

        userRepository.delete(user);
    }

    public User checkLogin(String username, String password) {
        User user = userRepository.checkByUsernameAndPassword(username, password);
        if (user == null) {
            throw new ApiException("Cannot find user");
        }
        return user;
    }

    public User getUserByEmail(String email) {
        User user = userRepository.getUserByEmail(email);
        if (user == null) {
            throw new ApiException("Cannot find user with selected email");
        }
        return user;
    }

    public List<User> getAllUserWithRole(String role) {
        List<User> users = userRepository.getUserByRole(role);
        if (users.isEmpty()) {
            throw new ApiException("Cannot find users with selected role");
        }
        return users;
    }

    public List<User> getUserByAgeEqualsOrAbove(Integer age) {
        List<User> users = userRepository.getUserByAgeAboveOrEquals(age);
        if (users.isEmpty()) {
            throw new ApiException("Cannot find users with selected age or above");
        }
        return users;
    }


}
