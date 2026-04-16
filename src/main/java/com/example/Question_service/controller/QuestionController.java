package com.example.Question_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Question_service.model.Question;
import com.example.Question_service.model.QuestionWrapper;
import com.example.Question_service.model.Responses;
import com.example.Question_service.service.QuestionService;

import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/questions")
public class QuestionController {
	@Autowired
	QuestionService service;
	
	
	@GetMapping("/allquestions")
	public ResponseEntity<List<Question>> getall() {
		return service.getallquestions();
	}
	
	@GetMapping("/category/{category}")
	public ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category){
		return service.getQuestion(category);
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> addQuestion(@RequestBody Question q){
		return service.addQuestion(q);
	}
	@GetMapping("generate")
	public ResponseEntity<List<Integer>> generateQn(@RequestParam String category,@RequestParam int quizNum){
		return service.generateQuestion(category,quizNum);
		
	}
	@PostMapping("getqnbyid")
	public ResponseEntity<List<QuestionWrapper>> getById(@RequestBody List<Integer> qnid){
		return service.getQnById(qnid);
	}
	
	@PostMapping("getscore")
	public ResponseEntity<Integer> getQuizScore(@RequestBody List<Responses> resp){
		return service.getScore(resp);
	}
		@PostMapping("getgrade")
	public ResponseEntity<Integer> getQuizgrade(@RequestBody List<Responses> resp){
		return service.getScore(resp);
	}

}
