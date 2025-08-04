package ua.foxminded.university_cms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
@ComponentScan(basePackages = "ua.foxminded.university_cms")
@EnableJpaRepositories("ua.foxminded.university_cms.repository")
public class UniversityCmsApplication {

    private static final Logger logger = LoggerFactory.getLogger(UniversityCmsApplication.class);

    public static void main(String[] args) {
        logger.info("University CMS Application is starting...");
        var context = SpringApplication.run(UniversityCmsApplication.class, args);
        ConfigurableEnvironment env = context.getEnvironment();
        logger.info("Active profiles: {}", (Object) env.getActiveProfiles());
    }

}
