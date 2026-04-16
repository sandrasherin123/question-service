package com.example.Question_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Jpa21Utils;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.Question_service.model.Question;
@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer>{

	public List<Question> findByCategory(String category);
	@Query(value = "SELECT q.id FROM question q WHERE q.category = :category ORDER BY RAND() LIMIT :numq", nativeQuery = true)
	List<Integer> getRandomQuestionByCategory(@Param("category") String category,
	                                           @Param("numq") int numq);
	
	
}
