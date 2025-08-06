package ua.foxminded.university_cms.service;

import java.util.List;

public interface UserManager<D> {

    D create(D dto);

    D findById(Long id);

    D findByAlias(String alias);

    D findByEmail(String email);

    List<D> findAll();

    D update(Long id, D dto);

    void remove(Long id);
}