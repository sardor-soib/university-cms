package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.service.EntityDtoMapper;
import ua.foxminded.university_cms.web.dto.AdminDto;

public class AdminMapper implements EntityDtoMapper<Admin, AdminDto> {

    @Override
    public AdminDto toDto(Admin entity) {
        return AdminDto.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .alias(entity.getAlias())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .role(entity.getRole().name())
                .build();
    }

    @Override
    public Admin toEntity(AdminDto dto) {
        Admin admin = new Admin();
        admin.setId(dto.getId());
        admin.setFirstName(dto.getFirstName());
        admin.setLastName(dto.getLastName());
        admin.setAlias(dto.getAlias());
        admin.setEmail(dto.getEmail());
        admin.setPassword(dto.getPassword());
        admin.setRole(Role.valueOf(dto.getRole()));
        return admin;
    }
}
