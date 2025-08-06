package ua.foxminded.university_cms.repository;

import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.Admin;

@Repository
public interface AdminRepository extends UserRepository<Admin> {
}