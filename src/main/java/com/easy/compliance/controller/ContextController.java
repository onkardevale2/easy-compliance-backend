package com.easy.compliance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.easy.compliance.entity.Context;
import com.easy.compliance.service.ContextServiceImpl;

@RestController
@RequestMapping(path = "/api/context")
public class ContextController {

	@Autowired
	private ContextServiceImpl service;
	
	@PostMapping
	public ResponseEntity<String> createContext(@RequestBody Context order){
		long contextId = service.createOrder(order);
		return new ResponseEntity<String>("Context is created with id -"+contextId, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Context>> getAllContexts(){
		return new ResponseEntity<List<Context>>(service.findAll(), HttpStatus.OK);
	}
	

	
	@GetMapping("/map")
	public ResponseEntity<String> updateContext(@RequestParam("contextId")String contextId,
			@RequestParam("ruleId")String ruleId){
		
		service.updateContext(contextId, ruleId);
		
		return new ResponseEntity<String>("Mapping done", HttpStatus.CREATED);
	}
	
	
	
}
