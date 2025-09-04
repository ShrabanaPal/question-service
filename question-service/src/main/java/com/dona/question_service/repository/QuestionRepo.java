package com.dona.question_service.repository;

import com.dona.question_service.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

    List<Question> findAllBylanguage(String language);

//    @Query(value = "SELECT * FROM ques q Where q.language = :language ORDER BY RAND() LIMIT :numQ" , nativeQuery = true)
//    List<Integer> findRandomQuestionByCategory(String language, int numQ);

    @Query(value = "SELECT q.id FROM ques q Where q.language = :languageName ORDER BY RAND() LIMIT :numQuestion" , nativeQuery = true)
    List<Integer> findRandormQuestionByLanguage(String languageName, Integer numQuestion);
}
