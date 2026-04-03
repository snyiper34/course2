package com.example.exam.service;

import com.example.exam.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Collection;
import static org.junit.jupiter.api.Assertions.*;

class JavaQuestionServiceTest {

    private JavaQuestionService service;

    @BeforeEach
    void setUp() {
        service = new JavaQuestionService();
    }

    @Test
    void testAddStringString() {
        int sizeBefore = service.getAll().size();
        service.add("Тест?", "Ответ");
        int sizeAfter = service.getAll().size();
        assertEquals(sizeBefore + 1, sizeAfter);
    }

    @Test
    void testAddQuestion() {
        int sizeBefore = service.getAll().size();
        service.add(new Question("Вопрос", "Ответ"));
        int sizeAfter = service.getAll().size();
        assertEquals(sizeBefore + 1, sizeAfter);
    }

    @Test
    void testRemove() {
        Question q = new Question("Вопрос", "Ответ");
        service.add(q);
        int sizeBefore = service.getAll().size();
        service.remove(q);
        int sizeAfter = service.getAll().size();
        assertEquals(sizeBefore - 1, sizeAfter);
    }

    @Test
    void testRemoveFromEmpty() {
        JavaQuestionService emptyService = new JavaQuestionService();
        for (Question q : emptyService.getAll()) {
            emptyService.remove(q);
        }
        assertThrows(IllegalArgumentException.class, () -> {
            emptyService.remove(new Question("Нет", "Такого"));
        });
    }

    @Test
    void testGetAll() {
        Collection<Question> all = service.getAll();
        assertNotNull(all);
        assertTrue(all.size() > 0);
    }

    @Test
    void testGetRandomQuestion() {
        Question q = service.getRandomQuestion();
        assertNotNull(q);
    }

    @Test
    void testGetRandomFromEmpty() {
        JavaQuestionService emptyService = new JavaQuestionService();
        for (Question q : emptyService.getAll()) {
            emptyService.remove(q);
        }
        assertThrows(IllegalStateException.class, () -> {
            emptyService.getRandomQuestion();
        });
    }

    @Test
    void testAddDuplicate() {
        service.add("Дубль", "Ответ");
        service.add("Дубль", "Ответ");
        long count = service.getAll().stream()
                .filter(q -> q.getQuestion().equals("Дубль"))
                .count();
        assertEquals(1, count);
    }
}