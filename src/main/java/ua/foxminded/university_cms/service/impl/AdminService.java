package ua.foxminded.university_cms.service.impl;

import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.AdminDto;

public class AdminService extends AbstractUserService<Admin, AdminDto> {

    public AdminService(UserRepository<Admin> userRepository, UserMapper<Admin, AdminDto> userMapper) {
        super(userRepository, userMapper);
    }
}
