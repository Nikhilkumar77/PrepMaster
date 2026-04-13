package com.interview.tracker.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "question_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionLog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;
    
    @Column(nullable = false, length = 500)
    private String question;
    
    @Column(columnDefinition = "TEXT")
    private String answer;
    
    @Column(nullable = false)
    private String category;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "VARCHAR(10)")
    private Difficulty difficulty;
    
    @Column(name = "times_reviewed")
    private Integer timesReviewed = 0;
    
    @Column(name = "times_correct")
    private Integer timesCorrect = 0;
    
    @Column(name = "last_reviewed")
    private LocalDateTime lastReviewed;
    
    @Column(name = "next_review")
    private LocalDateTime nextReview;
    
    @Column(name = "interval_days")
    private Integer intervalDays = 1;
    
    @Column(name = "ease_factor")
    private Double easeFactor = 2.5;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (nextReview == null) {
            nextReview = LocalDateTime.now();
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}