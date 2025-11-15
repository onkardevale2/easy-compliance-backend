package com.easy.compliance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.easy.compliance.entity.Job;
import com.easy.compliance.entity.Rule;
import com.easy.compliance.service.JobServiceImpl;
import com.easy.compliance.service.RuleServiceImpl;

@RestController
@RequestMapping(path = "/api/job")
public class JobController {

	@Autowired
	private JobServiceImpl service;
	
	@PostMapping
	public ResponseEntity<String> createJob(@RequestBody Job job){
		long jobId = service.createJob(job);
		return new ResponseEntity<String>("Job is created with id - "+jobId, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Job>> getAllRules(){
		return new ResponseEntity<List<Job>>(service.findAll(), HttpStatus.OK);
	}
	
	
	
	
}
