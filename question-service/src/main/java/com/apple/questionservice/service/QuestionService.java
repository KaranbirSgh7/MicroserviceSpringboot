package com.apple.questionservice.service;

import com.apple.questionservice.model.Question;
import com.apple.questionservice.model.QuestionWrapper;
import com.apple.questionservice.model.Response;
import com.apple.questionservice.repo.QuestionRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepo questionRepo;

    @Autowired
    private Environment environment;

    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions= questionRepo.findAll();
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        List<Question> questions= questionRepo.findByCategory(category);
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try{
            questionRepo.save(question);
            return new ResponseEntity<>("Success", HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer numQuestions) {
        List<Integer> questions= questionRepo.findRandomQuestionsByCategory(categoryName,numQuestions);
        System.out.println(environment.getProperty("local.server.port"));
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
        List<QuestionWrapper> questions= new ArrayList<>();
        for (Integer id : questionIds) {
            Optional<Question> question = questionRepo.findById(id);

            if (question.isPresent()) {
                Question ques = question.get();

                QuestionWrapper questionWrapper = new QuestionWrapper();
                questionWrapper.setId(id);
                questionWrapper.setQuestionTitle(ques.getQuestionTitle());
                questionWrapper.setOption1(ques.getOption1());
                questionWrapper.setOption2(ques.getOption2());
                questionWrapper.setOption3(ques.getOption3());
                questionWrapper.setOption4(ques.getOption4());
                questions.add(questionWrapper);
            }
        }
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }


    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int score=0;
        for(Response response:responses){
            Optional<Question> ques=questionRepo.findById(response.getId());

            if(ques.isPresent()){
                Question question=ques.get();
                if(response.getResponse().equals(question.getRightAnswer())){
                    score++;
                }
            }
        }
        return new ResponseEntity<>(score,HttpStatus.OK);
    }
}
