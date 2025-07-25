package ua.foxminded.university_cms.repository.entity;

import jakarta.persistence.Entity;
import ua.foxminded.university_cms.repository.Role;

@Entity
public class Admin extends User {

    public Admin() {
        super();
        this.role = Role.ADMIN;
    }

    public Admin(Long id, String firstName, String lastName, String alias, String email, String password) {
        super(id, firstName, lastName, alias, email, password);
        this.role = Role.ADMIN;
    }
}
