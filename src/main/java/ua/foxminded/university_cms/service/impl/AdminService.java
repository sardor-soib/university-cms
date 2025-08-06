package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.service.mapper.AdminMapper;
import ua.foxminded.university_cms.web.dto.AdminDto;

@Service
@Profile("!test")
public class AdminService extends UserService<Admin, AdminDto> {

    @Autowired
    public AdminService(UserRepository<Admin> userRepository, AdminMapper adminMapper) {
        super(userRepository, adminMapper, AdminDto::new);
    }
}