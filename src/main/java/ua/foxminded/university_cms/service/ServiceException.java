package ua.foxminded.university_cms.service;

public class ServiceException extends RuntimeException {

    public ServiceException(String message, Exception e) {
        super(message, e);
    }
}
