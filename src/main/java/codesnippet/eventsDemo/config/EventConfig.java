package codesnippet.eventsDemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ApplicationEventMulticaster;
import org.springframework.context.event.SimpleApplicationEventMulticaster;

@Configuration
public class EventConfig {

    @Bean
    public ApplicationEventMulticaster applicationEventMulticaster() {
        SimpleApplicationEventMulticaster simpleApplicationEventMulticaster=
                new SimpleApplicationEventMulticaster();

        simpleApplicationEventMulticaster.setErrorHandler(errorEvent -> {
            System.err.println("Error handling event: " + errorEvent.getMessage());
        });
        return simpleApplicationEventMulticaster;
    }
}
