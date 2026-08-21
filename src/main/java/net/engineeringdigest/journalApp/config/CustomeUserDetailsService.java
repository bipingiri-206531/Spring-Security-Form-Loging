package net.engineeringdigest.journalApp.config;

import net.engineeringdigest.journalApp.model.CustomUserDetails;
import net.engineeringdigest.journalApp.model.User;
import net.engineeringdigest.journalApp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CustomeUserDetailsService implements UserDetailsService {

    Logger log = LoggerFactory.getLogger(CustomeUserDetailsService.class);

    @Autowired
    private UserRepository userRepository;

    static Map<String, User> userMap = new HashMap<>();
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if(userMap.containsKey(username)) {
            log.info("User found in cache {}",username);
            return new CustomUserDetails(userMap.get(username));
        } else {
            log.info("User not found in cache {}", username);
            User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
            log.info("Loading user in cache {}", username);
            userMap.put(username, user);
            return new CustomUserDetails(user);
        }
    }
}
