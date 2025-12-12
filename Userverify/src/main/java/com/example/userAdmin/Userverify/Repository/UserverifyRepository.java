package com.example.userAdmin.Userverify.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.userAdmin.Userverify.Entity.Userverify;

public interface UserverifyRepository extends JpaRepository<Userverify, Long> {

    Optional<Userverify> findByUsername(String username);
}
