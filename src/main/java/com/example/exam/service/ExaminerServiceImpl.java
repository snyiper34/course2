package com.example.exam.service;

import com.example.exam.exception.InvalidAmountException;
import com.example.exam.model.Question;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        Collection<Question> allQuestions = questionService.getAll();

        if (amount > allQuestions.size()) {
            throw new InvalidAmountException(
                    "Запрошено " + amount + " вопросов, но доступно только " + allQuestions.size()
            );
        }

        if (amount <= 0) {
            throw new InvalidAmountException("Количество вопросов должно быть положительным");
        }

        Set<Question> uniqueQuestions = new LinkedHashSet<>();
        List<Question> questionList = new ArrayList<>(allQuestions);
        Random random = new Random();

        while (uniqueQuestions.size() < amount) {
            int randomIndex = random.nextInt(questionList.size());
            uniqueQuestions.add(questionList.get(randomIndex));
        }

        return uniqueQuestions;
    }
}