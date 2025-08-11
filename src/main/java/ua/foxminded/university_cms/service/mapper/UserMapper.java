package ua.foxminded.university_cms.service.mapper;

import java.util.List;

public interface UserMapper<E, D> {

    D toDto(E entity);

    E toEntity(D dto);

    List<D> toDtoList(List<E> entities);

    List<E> toEntityList(List<D> dtos);
}
