package com.apple.quizservice.service;

import com.apple.quizservice.client.QuestionClient;
import com.apple.quizservice.model.QuestionWrapper;
import com.apple.quizservice.model.Quiz;
import com.apple.quizservice.model.Response;
import com.apple.quizservice.repository.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    @Autowired
    QuizRepo quizRepo;

    @Autowired
    QuestionClient client;

    public ResponseEntity<String> createQuiz(String categoryName, Integer numQuestions, String title) {

        List<Integer> ques=client.getQuestionsForQuiz(categoryName,numQuestions);
        Quiz quiz=new Quiz();

        quiz.setTitle(title);
        quiz.setQuesIds(ques);

        quizRepo.save(quiz);

        return new ResponseEntity<>(ques.toString(), HttpStatus.OK);

    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {

        List<Integer> ids= quizRepo.getReferenceById(id).getQuesIds();

        List<QuestionWrapper> questionWrappers = client.getQuestionsFromId(ids);

        return new ResponseEntity<>(questionWrappers,HttpStatus.OK);

    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {

        Integer result= client.getScore(responses);

        return new ResponseEntity<>(result,HttpStatus.OK);

    }
}

