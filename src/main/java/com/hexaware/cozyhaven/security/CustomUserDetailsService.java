package com.hexaware.cozyhaven.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.hexaware.cozyhaven.entity.Admin;
import com.hexaware.cozyhaven.entity.HotelOwner;
import com.hexaware.cozyhaven.entity.User;
import com.hexaware.cozyhaven.repository.AdminRepository;
import com.hexaware.cozyhaven.repository.HotelOwnerRepository;
import com.hexaware.cozyhaven.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HotelOwnerRepository hotelOwnerRepository;

    @Autowired
    private AdminRepository adminRepository;


    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {


        Optional<User> user =
                userRepository.findByEmail(email);

        if (user.isPresent()) {

            return new CustomUserDetails(
                    user.get().getEmail(),
                    user.get().getPassword(),
                    user.get().getRole()
            );
        }


        Optional<HotelOwner> owner =
                hotelOwnerRepository.findByEmail(email);

        if (owner.isPresent()) {

            return new CustomUserDetails(
                    owner.get().getEmail(),
                    owner.get().getPassword(),
                    owner.get().getRole()
            );
        }


        Optional<Admin> admin =
                adminRepository.findByEmail(email);

        if (admin.isPresent()) {
        	 System.out.println("ADMIN FOUND : " + admin.get().getEmail());
        	    System.out.println("PASSWORD FROM DB : " + admin.get().getPassword());
            return new CustomUserDetails(
                    admin.get().getEmail(),
                    admin.get().getPassword(),
                    admin.get().getRole()
            );
        }


        throw new UsernameNotFoundException(
                "User not found with email : " + email
        );
    }
}




































//package com.hexaware.cozyhaven.security;
//
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//import com.hexaware.cozyhaven.entity.Admin;
//import com.hexaware.cozyhaven.entity.HotelOwner;
//import com.hexaware.cozyhaven.entity.User;
//import com.hexaware.cozyhaven.repository.AdminRepository;
//import com.hexaware.cozyhaven.repository.HotelOwnerRepository;
//import com.hexaware.cozyhaven.repository.UserRepository;
//
//@Service
//public class CustomUserDetailsService implements UserDetailsService {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private HotelOwnerRepository hotelOwnerRepository;
//
//    @Autowired
//    private AdminRepository adminRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
//
//        User user = userRepository.findByEmail(email);
//
//        if (user!=null) {
//            return new CustomUserDetails(
//                    user.getEmail(),
//                    user.getPassword(),
//                    user.getRole());
//        }
//
//        Optional<HotelOwner> owner = hotelOwnerRepository.findByEmail(email);
//
//        if (owner.isPresent()) {
//            return new CustomUserDetails(
//                    owner.get().getEmail(),
//                    owner.get().getPassword(),
//                    owner.get().getRole());
//        }
//
//        Optional<Admin> admin = adminRepository.findByEmail(email);
//
//        if (admin.isPresent()) {
//            return new CustomUserDetails(
//                    admin.get().getEmail(),
//                    admin.get().getPassword(),
//                    admin.get().getRole());
//        }
//
//        throw new UsernameNotFoundException("User not found");
//    }
//}