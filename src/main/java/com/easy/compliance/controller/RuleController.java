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

import com.easy.compliance.entity.Rule;
import com.easy.compliance.service.RuleServiceImpl;

@RestController
@RequestMapping(path = "/api/rule")
public class RuleController {

	@Autowired
	private RuleServiceImpl service;
	
	@PostMapping
	public ResponseEntity<Long> createContext(@RequestBody Rule rule){
		long ruleId = service.createRule(rule);
		return new ResponseEntity<Long>(ruleId, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Rule>> getAllRules(){
		return new ResponseEntity<List<Rule>>(service.findAll(), HttpStatus.OK);
	}
	
}
