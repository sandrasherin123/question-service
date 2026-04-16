package com.example.Question_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.Question_service.model.Question;
import com.example.Question_service.model.QuestionWrapper;
import com.example.Question_service.model.Responses;
import com.example.Question_service.repository.QuestionRepository;


import jakarta.websocket.server.ServerEndpoint;

@Service
public class QuestionService {
	@Autowired
	QuestionRepository repo;
	
	
	public ResponseEntity<List<Question>> getallquestions(){
		try {
		return new ResponseEntity(repo.findAll(),HttpStatus.OK);
		}
		catch (Exception e) {
			System.out.println(e);
		}
		return new ResponseEntity<>(new ArrayList(),HttpStatus.BAD_REQUEST);
	}


	public ResponseEntity<List<Question>> getQuestion(String category) {
		try {
			return new ResponseEntity(repo.findByCategory(category),HttpStatus.OK);
			}
			catch (Exception e) {
				System.out.println(e);
			}
			return new ResponseEntity<>(new ArrayList(),HttpStatus.BAD_REQUEST);
		}
	


	public ResponseEntity<String> addQuestion(Question q) {
		// TODO Auto-generated method stub
		repo.save(q);
		return new ResponseEntity<>("success",HttpStatus.CREATED);
	}


	public ResponseEntity<List<Integer>> generateQuestion(String category, int quizNum) {
		List<Integer> qns = repo.getRandomQuestionByCategory(category,quizNum);
		return new ResponseEntity<>(qns,HttpStatus.OK);
	}


	public ResponseEntity<List<QuestionWrapper>> getQnById(List<Integer> qnid) {
		List<QuestionWrapper> wrap=new ArrayList<QuestionWrapper>();
		List<Question> qn=new ArrayList<Question>();
		
		for(Integer Question_id:qnid) {
			qn.add(repo.findById(Question_id).get());
			
		}
		for(Question q:qn) {
		    QuestionWrapper wrapper=new QuestionWrapper(q.getId(), q.getQuestiontitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
		    wrap.add(wrapper);
		}
		
		
		return new ResponseEntity<List<QuestionWrapper>>(wrap,HttpStatus.OK);
		
	}


	public ResponseEntity<Integer> getScore(List<Responses> resp) {
		
		int rightAnswer=0;
		
		for(Responses res:resp) {
			Optional<Question> qn = repo.findById(res.getId());
			if(res.getResponse().equals(qn.get().getRight_answer())) {
				rightAnswer++;
				
				
			}
			
		}
		return new ResponseEntity<Integer>(rightAnswer,HttpStatus.OK);
	}

}
