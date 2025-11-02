package com.easy.compliance.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.easy.compliance.entity.Context;
import com.easy.compliance.repository.ContextRepository;

@Service
public class ContextServiceImpl {

	@Autowired
	private ContextRepository repo;
	
	@Autowired
	private MongoTemplate mongoTemplate;
	
	@Autowired
    private SequenceGeneratorService sequenceGeneratorService;
	
	public List<Context> findAll(){
		
		List<Context> orders = repo.findAll();
		return orders;
	}
	
	
	public long createOrder(Context context) {
		if (context.getId() == null) {
            // Generate and set the ID manually, e.g., using UUID
			context.setId(java.util.UUID.randomUUID().toString());
        }
		context.setContextId(sequenceGeneratorService.generateSequence("context_sequence"));
		Context insert = mongoTemplate.insert(context, "context");
		return context.getContextId();
	}
}
