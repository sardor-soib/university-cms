package ua.foxminded.university_cms.service.mapper;

import org.springframework.stereotype.Component;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.web.dto.AdminDto;

@Component
public class AdminMapper implements UserMapper<Admin, AdminDto> {

    @Override
    public AdminDto toDto(Admin admin) {
        return fillUserDto(admin, AdminDto.builder()).build();
    }

    @Override
    public Admin toEntity(AdminDto dto) {
        return (Admin) fillUserEntity(dto);
    }
}
