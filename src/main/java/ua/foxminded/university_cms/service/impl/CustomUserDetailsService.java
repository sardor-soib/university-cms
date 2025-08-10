package ua.foxminded.university_cms.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.AdminRepository;
import ua.foxminded.university_cms.repository.StudentRepository;
import ua.foxminded.university_cms.repository.TeacherRepository;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.repository.entity.Teacher;

import java.util.Collections;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailsService.class);

    private final AdminRepository adminRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public CustomUserDetailsService(AdminRepository adminRepository, StudentRepository studentRepository, TeacherRepository teacherRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.info("Attempting to authenticate user: {}", username);
        
        // Master admin profile
        if ("admin".equals(username)) {
            logger.info("Using master admin profile");
            return User.builder()
                    .username("admin")
                    .password("admin")
                    .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN")))
                    .build();
        }
        
        // For testing: try with encoded password
        if (username.equals("admin")) {
            return User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("password"))
                    .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN")))
                    .build();
        }
        
        // Check if user is an admin in database
        Optional<Admin> admin = adminRepository.findByAlias(username);
        if (admin.isPresent()) {
            logger.info("Found admin user: {} with password: {}", admin.get().getAlias(), admin.get().getPassword());
            return User.builder()
                    .username(admin.get().getAlias())
                    .password(admin.get().getPassword())
                    .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN")))
                    .build();
        }
        
        // Check if user is a teacher
        Optional<Teacher> teacher = teacherRepository.findByAlias(username);
        if (teacher.isPresent()) {
            logger.info("Found teacher user: {}", teacher.get().getAlias());
            return User.builder()
                    .username(teacher.get().getAlias())
                    .password(teacher.get().getPassword())
                    .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_TEACHER")))
                    .build();
        }
        
        // Check if user is a student
        Optional<Student> student = studentRepository.findByAlias(username);
        if (student.isPresent()) {
            logger.info("Found student user: {}", student.get().getAlias());
            return User.builder()
                    .username(student.get().getAlias())
                    .password(student.get().getPassword())
                    .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_STUDENT")))
                    .build();
        }
        
        logger.info("User not found for username: {}", username);
        throw new UsernameNotFoundException("User not found: " + username);
    }
}