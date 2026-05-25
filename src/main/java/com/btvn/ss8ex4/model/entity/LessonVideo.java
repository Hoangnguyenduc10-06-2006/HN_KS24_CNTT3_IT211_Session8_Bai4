package com.btvn.ss8ex4.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lesson_videos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class LessonVideo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long courseId;
    private String videoUrl;
    private Boolean isFree;
}