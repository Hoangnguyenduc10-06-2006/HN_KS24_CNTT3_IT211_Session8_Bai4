package com.btvn.ss8ex4.service;

import com.btvn.ss8ex4.exception.AccessDeniedException;
import com.btvn.ss8ex4.exception.ResourceNotFoundException;
import com.btvn.ss8ex4.model.entity.LessonVideo;
import com.btvn.ss8ex4.repository.LessonVideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LessonService {
    private final LessonVideoRepository lessonVideoRepository;

    public String watchLesson(Long lessonId, String username) {
        LessonVideo video = lessonVideoRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Bài học với ID " + lessonId + " không tồn tại hoặc đã bị xóa."));

        if (!video.getIsFree()) {
            boolean hasPurchased = checkCourseOwnership(username, video.getCourseId());
            if (!hasPurchased) {
                throw new AccessDeniedException("Bạn chưa mua khóa học này. Hãy đăng ký để xem nội dung bài giảng.");
            }
        }

        return video.getVideoUrl();
    }

    private boolean checkCourseOwnership(String username, Long courseId) {
        return "vip".equalsIgnoreCase(username) || "admin".equalsIgnoreCase(username);
    }
}
