package com.example.SpringSecurity_InMemory.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        if(!username.equals("paras")){
//            throw  new UsernameNotFoundException("User not found");
//        }
//
//        String encodedPass=new BCryptPasswordEncoder().encode("root");
//
//        return User.withUsername("paras").password(encodedPass).roles("USER").build();


       String encoded = new BCryptPasswordEncoder().encode("root");

       if(username.equals("paras")){
           return User.withUsername("paras").password(encoded).roles("ADMIN").build();
       }

       String encoded2=new BCryptPasswordEncoder().encode("test");
       if(username.equals("prachi")){
           return User.withUsername("prachi").password(encoded2).roles("USER").build();
       }

       throw new UsernameNotFoundException("user not found");

    }
}
