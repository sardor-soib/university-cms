package ua.foxminded.university_cms;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

class UniversityCmsApplicationTests {

    private ListAppender<ILoggingEvent> listAppender;

    @BeforeEach
    void setUp() {
        LoggerContext context = (LoggerContext) LoggerFactory.getILoggerFactory();
        Logger logger = context.getLogger(UniversityCmsApplication.class);
        listAppender = new ListAppender<>();
        listAppender.start();
        logger.addAppender(listAppender);
    }

    @AfterEach
    void tearDown() {
        LoggerContext context = (LoggerContext) LoggerFactory.getILoggerFactory();
        Logger logger = context.getLogger(UniversityCmsApplication.class);
        logger.detachAppender(listAppender);
    }

    @Test
    void logsStartupMessage() {
        // Mock SpringApplication.run and environment
        ConfigurableApplicationContext mockContext = mock(ConfigurableApplicationContext.class);
        ConfigurableEnvironment mockEnv = mock(ConfigurableEnvironment.class);
        when(mockContext.getEnvironment()).thenReturn(mockEnv);
        when(mockEnv.getActiveProfiles()).thenReturn(new String[]{"dev"});

        // Use a spy to intercept SpringApplication.run
        try (var springAppMocked = mockStatic(SpringApplication.class)) {
            springAppMocked.when(() -> SpringApplication.run(eq(UniversityCmsApplication.class), any(String[].class)))
                    .thenReturn(mockContext);

            UniversityCmsApplication.main(new String[]{"arg1"});
        }

        List<ILoggingEvent> logsList = listAppender.list;
        assertThat(logsList.stream().anyMatch(event -> event.getFormattedMessage().contains("University CMS Application is starting..."))).isTrue();
        assertThat(logsList.stream().anyMatch(event -> event.getFormattedMessage().contains("Active profiles: [dev]"))).isTrue();
    }
}