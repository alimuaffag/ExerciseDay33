package sprinboot.usersmanagementsoftware.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 4,message = "Name cannot be less than 4 character")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;

    @NotEmpty(message = "Username cannot be empty")
    @Size(min = 4,message = "Username cannot be less than 4 character")
    @Column(columnDefinition = "varchar(20) not null unique")
    private String username;

    @NotEmpty(message = "Password cannot be empty")
    @Column(columnDefinition = "varchar(30) not null")
    private String password;

    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "must be valid email")
    @Column(columnDefinition = "varchar(30) not null unique")
    private String email;

    @NotEmpty(message = "Role cannot be empty")
    @Pattern(regexp = "^user|admin$",message = "Role must be User or Admin")
    private String role;

    @NotNull(message = "Age cannot be null")
    @Positive(message = "Age must be positive")
    private Integer age;
}
