package ua.foxminded.university_cms.service.mapper;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface EntityDtoMapper<E, D> {
    D toDto(E entity);

    E toEntity(D dto);

    default List<D> toDtoList(List<E> entities) {
        return entities.stream()
                .map(this::toDto)
                .toList();
    }

    default List<E> toEntityList(List<D> dtos) {
        return dtos.stream()
                .map(this::toEntity)
                .toList();
    }
}

