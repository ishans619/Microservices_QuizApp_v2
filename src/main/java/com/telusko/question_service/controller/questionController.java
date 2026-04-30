package com.telusko.question_service.controller;


import com.telusko.question_service.model.ApiResponse;
import com.telusko.question_service.model.Question;
import com.telusko.question_service.model.QuestionWrapper;
import com.telusko.question_service.model.Response;
import com.telusko.question_service.service.JokeService;
import com.telusko.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/question")
public class questionController {

    @Autowired
    QuestionService service;

    @Autowired
    JokeService jokeService;

    @GetMapping("/test")
    public Map<String, Object> test(){
        Map<String, Object> response = new HashMap<>();

        response.put("message", "Quiz API working");
        response.put("joke", jokeService.getJoke());

        return response;
    }

    @GetMapping("/allQuestions")
    public ApiResponse<List<Question>> getAllQuestions(){
        List<Question> allQuestions = service.getAllQuestions();
        return new ApiResponse<>(allQuestions, jokeService.getJoke());
    }

    @GetMapping("/category/{category}")
    public List<Question> getQuestionsByCategory(@PathVariable String category){
        return service.getQuestionsByCategory(category);
    }

    @PostMapping("/add")
    public String addQuestion(@RequestBody Question question){
        return service.addQuestion(question);
    }

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName, @RequestParam Integer numQuestions){
        return service.getQuestionsForQuiz(categoryName + "Hi", numQuestions);
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds){
        return service.getQuestionsFromIds(questionIds);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        return service.getScore(responses);
    }
}
