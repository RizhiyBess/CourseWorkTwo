package com.example.skypro.services;

import com.example.skypro.entities.Question;

import java.util.List;

public interface ExaminerService {
    List<Question> getQuestions(int count);
}