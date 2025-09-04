package com.dona.question_service.service;

import com.dona.question_service.model.Question;
import com.dona.question_service.model.QuestionWrapper;
import com.dona.question_service.model.Response;
import com.dona.question_service.repository.QuestionRepo;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Setter
@Service
public class QuestionService {

    @Autowired
    private QuestionRepo repo;

    //read  or fetch
    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
        return new ResponseEntity<>(repo.findAll() , HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    //read by language or fetch data by language
    public ResponseEntity<List<Question>> getQuestionByCategory(String language) {
        try {
        return new ResponseEntity<>(repo.findAllBylanguage(language) , HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.OK);
    }

    //add or provide new data
    public ResponseEntity<String> addQuestion(Question question) {
        repo.save(question);
        return  new ResponseEntity<>("Success" , HttpStatus.CREATED);
    }

    //update data
    public ResponseEntity<Question> updateQuestion(Question question) {
        try {
        if(repo.existsById(question.getId())){
            return  new ResponseEntity<>(repo.save(question) , HttpStatus.OK);
          }
        else{
            return null;
        }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    //delete the data
    public ResponseEntity<String> deleteQuestion(int id) {
        try{
            if(repo.existsById(id)){
                 repo.deleteById(id);
                return  new ResponseEntity<>("Question with ID " + id + " deleted successfully.", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Question with ID " + id + " not found.", HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.BAD_GATEWAY);
    }

    public ResponseEntity<List<Integer>> getQuestionForQuiz(String languageName, Integer numQuestion) {
        List<Integer> questions = repo.findRandormQuestionByLanguage(languageName , numQuestion);

        return  new ResponseEntity<>(questions ,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionById(List<Integer> questionId) {
        List<QuestionWrapper> wrappers = new ArrayList<>();
        List<Question> questions = new ArrayList<>();
        for(Integer id : questionId){
            questions.add(repo.findById(id).get());  //passing the value getting from database to add this into questionID
        }
        for(Question question : questions){
            QuestionWrapper wrapper = new QuestionWrapper();
            wrapper.setId(question.getId());
            wrapper.setQuestion(question.getQuestion());
            wrapper.setOption_a(question.getOption_a());
            wrapper.setOption_b(question.getOption_b());
            wrapper.setOption_c(question.getOption_c());
            wrapper.setOption_d(question.getOption_d());
            wrappers.add(wrapper);
        }
        return  new ResponseEntity<>(wrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScoreFromQuestion(List<Response> responses) {
        int right = 0;
        for(Response response : responses){
            Question questions = repo.findById(response.getId()).get();
            if(response.getResponse().equals(questions.getCorrect_option())){
                right++;
            }
        }
        return new ResponseEntity<>(right , HttpStatus.OK);
    }

}
