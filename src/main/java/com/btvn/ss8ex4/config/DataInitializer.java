package com.btvn.ss8ex4.config;

import com.btvn.ss8ex4.model.entity.LessonVideo;
import com.btvn.ss8ex4.repository.LessonVideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    private final LessonVideoRepository repository;

    @Bean
    CommandLineRunner initDatabase() {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new LessonVideo(null, 10L, "http://cdn.learning.com/free-intro.mp4", true));

                repository.save(new LessonVideo(null, 10L, "http://cdn.learning.com/premium-core.mp4", false));
                System.out.println(">>>>> Nạp dữ liệu học tập mẫu thành công! <<<<<");
            }
        };
    }
}