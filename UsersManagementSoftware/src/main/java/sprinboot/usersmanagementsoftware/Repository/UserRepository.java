package sprinboot.usersmanagementsoftware.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sprinboot.usersmanagementsoftware.Model.User;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Integer> {

    User findUsersById(Integer id);

    @Query("select u from User u where u.username=?1 and u.password=?2")
    User checkByUsernameAndPassword(String username,String password);

    @Query("select u from User u where u.email=?1")
    User getUserByEmail(String email);

    @Query("select u from User u where u.role=?1")
    List<User> getUserByRole(String role);

    @Query("select u from User u where u.age>=?1")
    List<User> getUserByAgeAboveOrEquals(Integer age);


}
