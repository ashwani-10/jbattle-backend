package com.example.JBattle.repository;

import com.example.JBattle.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question,Long> {

    @Query(value = "SELECT * FROM questions ORDER BY RANDOM() LIMIT 15",nativeQuery = true)
    List<Question> findRandomQuestions();
}
