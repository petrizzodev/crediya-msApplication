package co.com.crediya.logger.config;

import co.com.crediya.logger.LoggerAdapter;
import co.com.crediya.model.logs.gateway.LoggerGateway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoggerConfig {

    @Bean
    public LoggerGateway loggerGateway() {
        return new LoggerAdapter();
    }
}
