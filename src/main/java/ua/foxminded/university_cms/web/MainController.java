package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Value;

public class MainController {

    @Value("${spring.application.name}")
    String appName;
}
