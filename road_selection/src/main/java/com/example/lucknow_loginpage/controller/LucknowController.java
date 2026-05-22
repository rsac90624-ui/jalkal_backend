package com.example.lucknow_loginpage.controller;

import java.util.List;
import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.lucknow_loginpage.model.LucknowRoadNetModal;
import com.example.lucknow_loginpage.model.NagarNigamModal;
import com.example.lucknow_loginpage.model.UserCredentialModal;
import com.example.lucknow_loginpage.service.UserService;


@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LucknowController {
	@Autowired
	private UserService userservice;
	
	@Autowired
    private JdbcTemplate jdbcTemplate;
	
	/*
	 * @PostMapping("/register") public ResponseEntity<String>
	 * registerUser(@RequestBody NagarNigamModal user) { return
	 * ResponseEntity.ok("User registered successfully!"); }
	 */
       @GetMapping("/nagarnigam")
	    public List<NagarNigamModal> findByAll() {
	     return userservice.findByAll();
	    }
       
       @PostMapping("/userdetails")
	    public List<UserCredentialModal> findByAllUser() {
	     return userservice.findByAllUser();
       }
       @PostMapping("/login")
       public ResponseEntity<?> loginUser(@RequestBody Map<String, String> body) {

           String username = body.get("username");
           String password = body.get("password");

           boolean result = userservice.login(username, password);

           if (result)
               return ResponseEntity.ok("LOGIN_SUCCESS");
           else
               return ResponseEntity.status(401).body("INVALID_CREDENTIALS");
       }
       
       @PostMapping("/register")
       public ResponseEntity<?> register(@RequestBody UserCredentialModal user) {

           if (userservice.usernameExists(user.getUsername())) {
               return ResponseEntity.status(409).body("Username already exists");
           }

           if (userservice.nagarnigamExists(user.getNagarnigam())) {
               return ResponseEntity.status(409).body("Nagar Nigam already registered");
           }

           userservice.saveUser(user);
           return ResponseEntity.ok("REGISTERED_SUCCESSFULLY");
       }

       @GetMapping("/zonename")
	    public List<LucknowRoadNetModal> findByAllZoneName() {
	     return userservice.findByAllZoneName();
	    }
       
       @GetMapping("/wardno")
	    public List<LucknowRoadNetModal> findWardByZone(@RequestParam String zone_name) {
	     return userservice.findWardByZone(zone_name);
	    }

}