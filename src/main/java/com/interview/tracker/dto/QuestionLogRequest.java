package com.interview.tracker.dto;

import com.interview.tracker.entity.Difficulty;
import lombok.Data;

@Data
public class QuestionLogRequest {
    private String question;
    private String answer;
    private String category;
    private Difficulty difficulty;
}
