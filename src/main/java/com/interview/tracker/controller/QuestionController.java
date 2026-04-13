package com.interview.tracker.controller;

import com.interview.tracker.dto.QuestionLogRequest;
import com.interview.tracker.dto.ReviewRequest;
import com.interview.tracker.entity.QuestionLog;
import com.interview.tracker.entity.User;
import com.interview.tracker.service.QuestionService;
import com.interview.tracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @Autowired
    private UserService userService;

    private User getCurrentUser(Authentication authentication) {
        return userService.getUserByUsername(authentication.getName());
    }

    @PostMapping
    public ResponseEntity<?> createQuestion(@RequestBody QuestionLogRequest request, 
                                           Authentication authentication) {
        try {
            User user = getCurrentUser(authentication);
            QuestionLog questionLog = questionService.createQuestion(user, request);
            return ResponseEntity.ok(questionLog);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<QuestionLog>> getAllQuestions(Authentication authentication) {
        User user = getCurrentUser(authentication);
        List<QuestionLog> questions = questionService.getAllQuestions(user);
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<QuestionLog>> getQuestionsByCategory(@PathVariable String category,
                                                                     Authentication authentication) {
        User user = getCurrentUser(authentication);
        List<QuestionLog> questions = questionService.getQuestionsByCategory(user, category);
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/due")
    public ResponseEntity<List<QuestionLog>> getDueForReview(Authentication authentication) {
        User user = getCurrentUser(authentication);
        List<QuestionLog> questions = questionService.getDueForReview(user);
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getCategories(Authentication authentication) {
        User user = getCurrentUser(authentication);
        List<String> categories = questionService.getCategories(user);
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getStatistics(Authentication authentication) {
        User user = getCurrentUser(authentication);
        Map<String, Object> stats = questionService.getStatistics(user);
        return ResponseEntity.ok(stats);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateQuestion(@PathVariable Long id,
                                           @RequestBody QuestionLogRequest request,
                                           Authentication authentication) {
        try {
            User user = getCurrentUser(authentication);
            QuestionLog questionLog = questionService.updateQuestion(id, user, request);
            return ResponseEntity.ok(questionLog);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteQuestion(@PathVariable Long id, Authentication authentication) {
        try {
            User user = getCurrentUser(authentication);
            questionService.deleteQuestion(id, user);
            return ResponseEntity.ok(Map.of("message", "Question deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/review")
    public ResponseEntity<?> recordReview(@RequestBody ReviewRequest request,
                                         Authentication authentication) {
        try {
            User user = getCurrentUser(authentication);
            QuestionLog questionLog = questionService.recordReview(request, user);
            return ResponseEntity.ok(questionLog);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
