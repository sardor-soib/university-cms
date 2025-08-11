package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.service.mapper.AdminMapper;
import ua.foxminded.university_cms.web.dto.AdminDto;

@Service
public class AdminService extends AbstractUserService<Admin, AdminDto> {

    @Autowired
    public AdminService(UserRepository<Admin> userRepository, AdminMapper adminMapper) {
        super(userRepository, adminMapper, "Administrator");
    }
}