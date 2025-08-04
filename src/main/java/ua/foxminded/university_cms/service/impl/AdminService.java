package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.AdminRepository;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.AdminDto;

@Service
public class AdminService extends AbstractUserService<Admin, AdminDto> {

    AdminRepository adminRepository;
    UserMapper<Admin, AdminDto> userMapper;

    @Autowired
    public AdminService(AdminRepository adminRepository, UserMapper<Admin, AdminDto> userMapper) {
        super(adminRepository, userMapper);
        this.adminRepository = adminRepository;
        this.userMapper = userMapper;
    }
}
