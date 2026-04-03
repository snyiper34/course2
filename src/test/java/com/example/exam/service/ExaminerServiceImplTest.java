package com.example.exam.service;

import com.example.exam.exception.InvalidAmountException;
import com.example.exam.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Collection;
import static org.junit.jupiter.api.Assertions.*;

class ExaminerServiceImplTest {

    private ExaminerService examinerService;
    private JavaQuestionService questionService;

    @BeforeEach
    void setUp() {
        questionService = new JavaQuestionService();
        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    void testGetQuestionsValidAmount() {
        Collection<Question> result = examinerService.getQuestions(2);
        assertEquals(2, result.size());
    }

    @Test
    void testGetQuestionsZero() {
        assertThrows(InvalidAmountException.class, () -> {
            examinerService.getQuestions(0);
        });
    }

    @Test
    void testGetQuestionsTooMany() {
        int total = questionService.getAll().size();
        assertThrows(InvalidAmountException.class, () -> {
            examinerService.getQuestions(total + 1);
        });
    }

    @Test
    void testGetQuestionsUnique() {
        Collection<Question> result = examinerService.getQuestions(3);
        long uniqueCount = result.stream().distinct().count();
        assertEquals(result.size(), uniqueCount);
    }
}