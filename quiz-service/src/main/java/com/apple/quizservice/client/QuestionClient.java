package com.apple.quizservice.client;

import com.apple.quizservice.model.QuestionWrapper;
import com.apple.quizservice.model.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Component
@FeignClient(name = "QUESTION-SERVICE")
public interface QuestionClient {

    @GetMapping("/question/generate")
    List<Integer> getQuestionsForQuiz(@RequestParam String categoryName, @RequestParam Integer numQuestions);

    @PostMapping("/question/getQuestions")
    List<QuestionWrapper> getQuestionsFromId(@RequestBody List<Integer> questionIds);

    @PostMapping("/question/getScore")
    Integer getScore(@RequestBody List<Response> responses);

}
//, url = "http://localhost:8080/question"