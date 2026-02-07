package com.ehu.javacafe.configuration;

import com.ehu.javacafe.repository.BeverageRepository;
import com.ehu.javacafe.repository.impl.DBBeverageRepository;
import com.ehu.javacafe.repository.impl.JSONBeverageRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:application.properties")
public class RepoConfig {

    @Bean
    public BeverageRepository beverageRepository(
            @Value("${moon.phase}") String moonPhase,
            DBBeverageRepository dbRepository,
            JSONBeverageRepository jsonRepository) {

        if ("waxing".equalsIgnoreCase(moonPhase)) {
            return dbRepository;
        } else {
            return jsonRepository;
        }
    }
}
