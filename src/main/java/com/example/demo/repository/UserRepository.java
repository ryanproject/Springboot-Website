package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

//import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, String> {
    User findByUserid(String userid);
}


// public interface UserRepository extends JpaRepository<User, String> {

//     Optional<User> findByUsername(String username);

//     Optional<User> findByEmail(String email);

//     User save(User user);
// }
