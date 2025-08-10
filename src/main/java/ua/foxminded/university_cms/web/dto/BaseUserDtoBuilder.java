package ua.foxminded.university_cms.web.dto;

public abstract class BaseUserDtoBuilder<T extends BaseUserDtoBuilder<T>> {
    protected Long id;
    protected String fullName;
    protected String alias;
    protected String email;
    protected String password;
    protected String role;

    @SuppressWarnings("unchecked")
    protected T self() {
        return (T) this;
    }

    public T id(Long id) {
        this.id = id;
        return self();
    }

    public T fullName(String fullName) {
        this.fullName = fullName;
        return self();
    }

    public T alias(String alias) {
        this.alias = alias;
        return self();
    }

    public T email(String email) {
        this.email = email;
        return self();
    }

    public T password(String password) {
        this.password = password;
        return self();
    }

    public T role(String role) {
        this.role = role;
        return self();
    }
}

