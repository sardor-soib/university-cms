package ua.foxminded.university_cms.repository.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import ua.foxminded.university_cms.repository.Role;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    public Admin() {
        super();
    }

    public Admin(Long id, String fullName, String alias, String email, String password) {
        super(id, fullName, alias, email, password);
    }

    @Override
    public Role getRole() {
        return Role.ADMIN;
    }
}
