package ua.foxminded.university_cms.service;

import java.util.List;
import java.util.Optional;

public interface UserService<E, D> {

    boolean isExist(D dto);

    Optional<D> getById(D dto);

    Optional<D> getByAlias(D dto);

    Optional<D> getByEmail(D dto);

    D save(D dto);

    void delete(D dto);

    List<D> getAll();
}