package com.hexaware.cozyhaven.auth;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.cozyhaven.entity.Admin;
import com.hexaware.cozyhaven.entity.HotelOwner;
import com.hexaware.cozyhaven.entity.User;
import com.hexaware.cozyhaven.jwt.JwtService;
import com.hexaware.cozyhaven.repository.AdminRepository;
import com.hexaware.cozyhaven.repository.HotelOwnerRepository;
import com.hexaware.cozyhaven.repository.UserRepository;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private HotelOwnerRepository hotelOwnerRepository;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
    	 System.out.println("LOGIN API CALLED");
        try {

            Authentication authentication =
                    authenticationManager.authenticate(
                            new UsernamePasswordAuthenticationToken(
                                    request.getEmail(),
                                    request.getPassword()));

            String token = jwtService.generateToken(authentication.getName());

            String email = request.getEmail();

            // USER
            User user = userRepository.findByEmail(email).orElse(null);

            if (user != null) {
                return ResponseEntity.ok(
                        new LoginResponse(
                                token,
                                user.getUserId(),
                                user.getRole(),
                                user.getEmail()));
            }

            // ADMIN
            Admin admin = adminRepository.findByEmail(email).orElse(null);

            if (admin != null) {
                return ResponseEntity.ok(
                        new LoginResponse(
                                token,
                                admin.getAdminId(),
                                admin.getRole(),
                                admin.getEmail()));
            }

            // HOTEL OWNER
            HotelOwner owner = hotelOwnerRepository.findByEmail(email).orElse(null);

            if (owner != null) {
                return ResponseEntity.ok(
                        new LoginResponse(
                                token,
                                owner.getOwnerId(),
                                owner.getRole(),
                                owner.getEmail()));
            }
            
            return ResponseEntity.status(404)
                    .body(Map.of("message", "User not found"));

        } catch (AuthenticationException ex) {

            return ResponseEntity.status(401)
                    .body(Map.of(
                            "message",
                            "Invalid email or password"));

        }
    }

}