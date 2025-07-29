package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.web.dto.AdminDto;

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
