package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.AdminDto;

@Service
public class AdminService extends AbstractUserService<Admin, AdminDto> {

    UserRepository<Admin> userRepository;
    UserMapper<Admin, AdminDto> userMapper;

    @Autowired
    public AdminService(UserRepository<Admin> userRepository, UserMapper<Admin, AdminDto> userMapper) {
        super(userRepository, userMapper, AdminDto::new);
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }
}
