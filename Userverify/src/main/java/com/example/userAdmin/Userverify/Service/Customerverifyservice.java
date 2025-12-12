package com.example.userAdmin.Userverify.Service;

import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.userAdmin.Userverify.Entity.Userverify;
import com.example.userAdmin.Userverify.Repository.UserverifyRepository;

@Service
public class Customerverifyservice implements UserDetailsService {

    private final UserverifyRepository userverifyrepository;

    public Customerverifyservice(UserverifyRepository userverifyrepository) {
        this.userverifyrepository = userverifyrepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Userverify user = userverifyrepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.getRoles()
                        .stream()
                        .map(role -> new SimpleGrantedAuthority(role.getName()))
                        .collect(Collectors.toList())
        );
    }
}
