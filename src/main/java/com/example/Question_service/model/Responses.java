package com.example.Question_service.model;

public class Responses {
	
	private Integer id;
	private String response;
	public Responses(Integer id, String response) {
		super();
		this.id = id;
		this.response = response;
	}
	public Responses() {
		super();
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
	}
	@Override
	public String toString() {
		return "Responses [id=" + id + ", response=" + response + "]";
	}
	
	

}
