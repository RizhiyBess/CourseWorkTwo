package com.example.skypro.controllers;

import com.example.skypro.entities.Question;
import com.example.skypro.services.JavaQuestionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final JavaQuestionService service;

    public JavaQuestionController(JavaQuestionService service) {
        this.service = service;
    }

    @GetMapping()
    public List<Question> getAllQuestions() {
        return service.getAll();
    }

    @GetMapping("/add")
    public boolean addQuestion(@RequestParam String question, @RequestParam String answer) {
        return service.addQuestion(new Question(question, answer));
    }

    @GetMapping("/remove")
    public boolean deleteQuestion(@RequestParam String question, @RequestParam String answer) {
        return service.removeQuestionByContent(question, answer);
    }
}