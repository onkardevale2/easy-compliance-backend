package com.easy.compliance.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.easy.compliance.entity.Rule;
import com.easy.compliance.repository.RuleRepository;

@Service
public class RuleServiceImpl {

	@Autowired
	private RuleRepository repo;
	
	@Autowired
	private MongoTemplate mongoTemplate;
	
	@Autowired
    private SequenceGeneratorService sequenceGeneratorService;
	
	public List<Rule> findAll(){
		
		List<Rule> ruleList = repo.findAll();
		return ruleList;
	}
	
	
	public long createRule(Rule rule) {
		if (rule.getId() == null) {
            // Generate and set the ID manually, e.g., using UUID
			rule.setId(java.util.UUID.randomUUID().toString());
        }
		rule.setRuleId(sequenceGeneratorService.generateSequence("rule_sequence"));
		Rule insert = mongoTemplate.insert(rule, "rule");
		return rule.getRuleId();
	}
}
