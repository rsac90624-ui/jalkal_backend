package com.example.lucknow_loginpage.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import com.example.lucknow_loginpage.model.LucknowRoadNetModal;
import com.example.lucknow_loginpage.model.NagarNigamModal;
import com.example.lucknow_loginpage.model.UserCredentialModal;
import com.example.lucknow_loginpage.repository.UserRepository;

@Service
public class UserService {
	 @Autowired 
    private  UserRepository userRepository;
	 
	 @Autowired
	    private JdbcTemplate jdbcTemplate;

	public List<NagarNigamModal> findByAll() {
		return userRepository.findByAll();
	}
	
	public List<LucknowRoadNetModal> findByAllZoneName() {
		return userRepository.findByAllZoneName();
	}
	
	public List<LucknowRoadNetModal> findWardByZone(String zone_name) {
		return userRepository.findWardByZone(zone_name);
	}
	
	public List<UserCredentialModal> findByAllUser() {
		return userRepository.findByAllUser();
	}
	public String loginOrRegister(UserCredentialModal user) {

        if (userRepository.validateUser(user.getUsername(), user.getPassword())) {
            return "LOGIN_SUCCESS";
        }

        if (userRepository.usernameExists(user.getUsername())) {
            return "INVALID_PASSWORD";
        }

        if (userRepository.nagarnigamExists(user.getNagarnigam())) {
            return "NAGARNIGAM_ALREADY_REGISTERED";
        }
        userRepository.saveUser(user);
        return "REGISTERED_SUCCESSFULLY";
    }
	
	 public boolean usernameExists(String username) {
	        return userRepository.usernameExists(username);
	    }

	    public boolean nagarnigamExists(String nagarnigam) {
	        return userRepository.nagarnigamExists(nagarnigam);
	    }

	    public void saveUser(UserCredentialModal user) {
	        userRepository.saveUser(user);
	    }

	    public boolean login(String username, String password) {
	        String sql = "SELECT COUNT(*) FROM users_from_up WHERE username=? AND password=?";
	        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, username, password);
	        System.out.println(sql);
	        return count != null && count == 1;
	    }
	    
	    public String register(String username, String password, String nagarnigam) {
	        // Username
	        String sql1 = "SELECT COUNT(*) FROM users_from_up WHERE username=?";
	        Integer count1 = jdbcTemplate.queryForObject(sql1, Integer.class, username);
	        if (count1 != null && count1 > 0) return "USERNAME_ALREADY_EXISTS";

	        // Nagar Nigam 
	        String sql2 = "SELECT COUNT(*) FROM users_from_up WHERE nagarnigam=?";
	        Integer count2 = jdbcTemplate.queryForObject(sql2, Integer.class, nagarnigam);
	        if (count2 != null && count2 > 0) return "NAGARNIGAM_ALREADY_EXISTS";

	        // Insert new user
	        String sql3 = "INSERT INTO users_from_up(username,password,nagarnigam) VALUES(?,?,?)";
	        jdbcTemplate.update(sql3, username, password, nagarnigam);

	        return "SUCCESS";
	    }

		
}
