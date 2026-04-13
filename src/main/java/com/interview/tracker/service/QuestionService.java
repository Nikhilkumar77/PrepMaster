package com.interview.tracker.service;

import com.interview.tracker.dto.QuestionLogRequest;
import com.interview.tracker.dto.ReviewRequest;
import com.interview.tracker.entity.QuestionLog;
import com.interview.tracker.entity.User;
import com.interview.tracker.repository.QuestionLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    @Autowired
    private QuestionLogRepository questionLogRepository;

    @Autowired
    private SpacedRepetitionService spacedRepetitionService;

    public QuestionLog createQuestion(User user, QuestionLogRequest request) {
        QuestionLog questionLog = new QuestionLog();
        questionLog.setUser(user);
        questionLog.setQuestion(request.getQuestion());
        questionLog.setAnswer(request.getAnswer());
        questionLog.setCategory(request.getCategory());
        questionLog.setDifficulty(request.getDifficulty());
        
        return questionLogRepository.save(questionLog);
    }

    public QuestionLog updateQuestion(Long id, User user, QuestionLogRequest request) {
        QuestionLog questionLog = questionLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        
        if (!questionLog.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access");
        }

        questionLog.setQuestion(request.getQuestion());
        questionLog.setAnswer(request.getAnswer());
        questionLog.setCategory(request.getCategory());
        questionLog.setDifficulty(request.getDifficulty());

        return questionLogRepository.save(questionLog);
    }

    public void deleteQuestion(Long id, User user) {
        QuestionLog questionLog = questionLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        
        if (!questionLog.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access");
        }

        questionLogRepository.delete(questionLog);
    }

    public List<QuestionLog> getAllQuestions(User user) {
        return questionLogRepository.findByUser(user);
    }

    public List<QuestionLog> getQuestionsByCategory(User user, String category) {
        return questionLogRepository.findByUserAndCategory(user, category);
    }

    public List<QuestionLog> getDueForReview(User user) {
        return questionLogRepository.findDueForReview(user, LocalDateTime.now());
    }

    public List<String> getCategories(User user) {
        return questionLogRepository.findDistinctCategoriesByUser(user);
    }

    @Transactional
    public QuestionLog recordReview(ReviewRequest request, User user) {
        QuestionLog questionLog = questionLogRepository.findById(request.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found"));
        
        if (!questionLog.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access");
        }

        spacedRepetitionService.updateReviewSchedule(questionLog, request.getPerformance());
        
        return questionLogRepository.save(questionLog);
    }

    public Map<String, Object> getStatistics(User user) {
        Long totalQuestions = questionLogRepository.countByUser(user);
        Long dueForReview = questionLogRepository.countDueForReview(user, LocalDateTime.now());
        List<QuestionLog> allQuestions = questionLogRepository.findByUser(user);
        
        int totalReviews = allQuestions.stream()
                .mapToInt(QuestionLog::getTimesReviewed)
                .sum();
        
        int totalCorrect = allQuestions.stream()
                .mapToInt(QuestionLog::getTimesCorrect)
                .sum();
        
        int overallSuccessRate = totalReviews > 0 ? (totalCorrect * 100 / totalReviews) : 0;
        
        Map<String, Long> categoryCount = allQuestions.stream()
                .collect(Collectors.groupingBy(QuestionLog::getCategory, Collectors.counting()));

        return Map.of(
                "totalQuestions", totalQuestions,
                "dueForReview", dueForReview,
                "totalReviews", totalReviews,
                "overallSuccessRate", overallSuccessRate,
                "categoryCount", categoryCount
        );
    }
}
