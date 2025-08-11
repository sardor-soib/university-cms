package ua.foxminded.university_cms.service.mapper;

import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.web.dto.AdminDto;

import java.util.List;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true)
)
public interface AdminMapper extends UserMapper<Admin, AdminDto> {

    @Mapping(target = "password", ignore = true)
    AdminDto toDto(Admin admin);

    @Mapping(target = "password", ignore = true)
    Admin toEntity(AdminDto adminDto);

    @Override
    List<AdminDto> toDtoList(List<Admin> admins);

    @Override
    List<Admin> toEntityList(List<AdminDto> adminDtos);


}
