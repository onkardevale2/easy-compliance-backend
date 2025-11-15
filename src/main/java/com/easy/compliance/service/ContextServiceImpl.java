package com.easy.compliance.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.CriteriaDefinition;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.easy.compliance.entity.Context;
import com.easy.compliance.repository.ContextRepository;
import com.mongodb.client.result.UpdateResult;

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
		Context insert =  mongoTemplate.insert(context, "context");
		return context.getContextId();
	}
	
	public void updateContext(String contextID, String ruleId) {
		
		Query query = new Query();
		query.addCriteria(Criteria.where("contextId").is(Long.valueOf(contextID)));
		Update update = new Update();
		update.set("ruleId", ruleId);
		
		UpdateResult updateResult = mongoTemplate.updateFirst(query,update, "context");
		
		System.out.println("update"+updateResult.getModifiedCount());
	}
}
