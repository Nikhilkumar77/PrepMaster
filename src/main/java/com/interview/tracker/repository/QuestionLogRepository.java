package com.interview.tracker.repository;

import com.interview.tracker.entity.Difficulty;
import com.interview.tracker.entity.QuestionLog;
import com.interview.tracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface QuestionLogRepository extends JpaRepository<QuestionLog, Long> {
    List<QuestionLog> findByUser(User user);
    List<QuestionLog> findByUserAndCategory(User user, String category);
    List<QuestionLog> findByUserAndDifficulty(User user, Difficulty difficulty);
    
    @Query("SELECT DISTINCT q.category FROM QuestionLog q WHERE q.user = :user")
    List<String> findDistinctCategoriesByUser(User user);
    
    @Query("SELECT q FROM QuestionLog q WHERE q.user = :user AND q.nextReview <= :now ORDER BY q.nextReview ASC")
    List<QuestionLog> findDueForReview(User user, LocalDateTime now);
    
    @Query("SELECT COUNT(q) FROM QuestionLog q WHERE q.user = :user")
    Long countByUser(User user);
    
    @Query("SELECT COUNT(q) FROM QuestionLog q WHERE q.user = :user AND q.nextReview <= :now")
    Long countDueForReview(User user, LocalDateTime now);
}
