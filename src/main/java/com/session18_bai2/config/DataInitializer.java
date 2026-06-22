package com.session18_bai2.config;

import com.session18_bai2.entity.Role;
import com.session18_bai2.entity.RoleName;
import com.session18_bai2.entity.User;
import com.session18_bai2.repository.RoleRepository;
import com.session18_bai2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.Collections;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (roleRepository.count() == 0) {
            roleRepository.save(new Role(RoleName.ROLE_ADMIN));
            roleRepository.save(new Role(RoleName.ROLE_STAFF));
            roleRepository.save(new Role(RoleName.ROLE_CUSTOMER));
        }

        if (userRepository.count() == 0) {
            Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException("Role not found"));
            User admin = new User("admin", passwordEncoder.encode("admin123"));
            admin.setRoles(Collections.singleton(adminRole));
            userRepository.save(admin);

            Role staffRole = roleRepository.findByName(RoleName.ROLE_STAFF)
                    .orElseThrow(() -> new RuntimeException("Role not found"));
            User staff = new User("staff", passwordEncoder.encode("staff123"));
            staff.setRoles(Collections.singleton(staffRole));
            userRepository.save(staff);

            Role customerRole = roleRepository.findByName(RoleName.ROLE_CUSTOMER)
                    .orElseThrow(() -> new RuntimeException("Role not found"));
            User customer = new User("customer", passwordEncoder.encode("customer123"));
            customer.setRoles(Collections.singleton(customerRole));
            userRepository.save(customer);
        }
    }
}
