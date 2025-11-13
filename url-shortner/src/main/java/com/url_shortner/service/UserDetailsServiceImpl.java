package com.url_shortner.service;

import com.url_shortner.models.User;
import com.url_shortner.respository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    UserRepository userRepository; //interact with User model

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)//User -> User model
                .orElseThrow(()-> new UsernameNotFoundException(username + " not found."));
        return UserDeatilsImpl.build(user);
    }
}
