package com.example.skypro.services;

import com.example.skypro.entities.Question;

import java.util.List;

public interface QuestionService {
    List<Question> getAll();
    boolean addQuestion(Question question);
    boolean removeQuestionByContent(String question, String answer);
    Question getRandomQuestion();
}