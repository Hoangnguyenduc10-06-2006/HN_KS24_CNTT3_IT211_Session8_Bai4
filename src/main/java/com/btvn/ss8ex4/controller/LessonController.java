package com.btvn.ss8ex4.controller;

import com.btvn.ss8ex4.service.LessonService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
@Validated
public class LessonController {
    private final LessonService lessonService;

    @GetMapping("/watch")
    public ResponseEntity<String> watchLesson(
            @RequestHeader(value = "X-User", required = false, defaultValue = "GUEST") String username,
            @Min(value = 1, message = "ID bài học phải là số nguyên dương lớn hơn hoặc bằng 1.")
            @RequestParam("lessonId") Long lessonId) {

        String videoUrl = lessonService.watchLesson(lessonId, username);
        return ResponseEntity.ok(videoUrl);
    }
}