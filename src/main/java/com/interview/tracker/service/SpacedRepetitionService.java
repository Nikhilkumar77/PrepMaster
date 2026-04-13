package com.interview.tracker.service;

import com.interview.tracker.entity.QuestionLog;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * Spaced Repetition Service using SM-2 Algorithm
 * Performance scale: 0-5
 * 0: Complete blackout
 * 1: Incorrect, but felt familiar
 * 2: Correct with difficulty
 * 3: Correct with hesitation
 * 4: Correct easily
 * 5: Perfect recall
 */
@Service
public class SpacedRepetitionService {

    public void updateReviewSchedule(QuestionLog questionLog, int performance) {
        questionLog.setLastReviewed(LocalDateTime.now());
        questionLog.setTimesReviewed(questionLog.getTimesReviewed() + 1);

        // Clamp performance between 0 and 5
        performance = Math.max(0, Math.min(5, performance));

        // Count as correct if performance >= 3
        if (performance >= 3) {
            questionLog.setTimesCorrect(questionLog.getTimesCorrect() + 1);
        }

        // Calculate new ease factor
        double easeFactor = questionLog.getEaseFactor();
        easeFactor = easeFactor + (0.1 - (5 - performance) * (0.08 + (5 - performance) * 0.02));
        
        // Minimum ease factor is 1.3
        if (easeFactor < 1.3) {
            easeFactor = 1.3;
        }
        questionLog.setEaseFactor(easeFactor);

        // Calculate new interval
        int intervalDays = questionLog.getIntervalDays();
        
        if (performance < 3) {
            // Reset interval if performance is poor
            intervalDays = 1;
        } else {
            // Increase interval based on previous interval and ease factor
            if (questionLog.getTimesReviewed() == 1) {
                intervalDays = 1;
            } else if (questionLog.getTimesReviewed() == 2) {
                intervalDays = 6;
            } else {
                intervalDays = (int) Math.round(intervalDays * easeFactor);
            }
        }

        questionLog.setIntervalDays(intervalDays);
        
        // Set next review date
        LocalDateTime nextReview = LocalDateTime.now().plusDays(intervalDays);
        questionLog.setNextReview(nextReview);
    }

    public int getSuccessRate(QuestionLog questionLog) {
        if (questionLog.getTimesReviewed() == 0) {
            return 0;
        }
        return (int) Math.round((questionLog.getTimesCorrect() * 100.0) / questionLog.getTimesReviewed());
    }
}
