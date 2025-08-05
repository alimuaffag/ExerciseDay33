package sprinboot.usersmanagementsoftware.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import sprinboot.usersmanagementsoftware.API.ApiResponse;
import sprinboot.usersmanagementsoftware.Model.User;
import sprinboot.usersmanagementsoftware.Service.UserService;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUser() {
        return ResponseEntity.status(200).body(userService.getAllUser());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("New user added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,
                                        @Valid @RequestBody User user, Errors errors) {

        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.updateUser(id, user);
        return ResponseEntity.status(200).body(new ApiResponse("user updated successfully"));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("Employee deleted successfully"));
    }

    @GetMapping("/check-login/{username}/{password}")
    public ResponseEntity<?> checkLogin(@PathVariable String username, @PathVariable String password) {
        return ResponseEntity.status(200).body(userService.checkLogin(username, password));
    }

    @GetMapping("/get-by-email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        return ResponseEntity.status(200).body(userService.getUserByEmail(email));
    }

    @GetMapping("/get-by-role/{role}")
    public ResponseEntity<?> getAllUserWithRole(@PathVariable String role) {
        return ResponseEntity.status(200).body(userService.getAllUserWithRole(role));
    }

    @GetMapping("/get-by-age/{age}")
    public ResponseEntity<?> getUserByAgeEqualsOrAbove(@PathVariable Integer age) {
        return ResponseEntity.status(200).body(userService.getUserByAgeEqualsOrAbove(age));
    }


}
