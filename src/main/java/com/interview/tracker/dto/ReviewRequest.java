package com.interview.tracker.dto;

import lombok.Data;

@Data
public class ReviewRequest {
    private Long questionId;
    private Integer performance; // 0-5: 0=total blank, 1=wrong, 2=hard, 3=good, 4=easy, 5=perfect
}
