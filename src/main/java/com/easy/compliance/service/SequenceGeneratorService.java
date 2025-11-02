package com.easy.compliance.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.data.mongodb.core.query.UpdateDefinition;
import org.springframework.stereotype.Service;

import com.easy.compliance.entity.DbSequence;

@Service
public class SequenceGeneratorService {

	@Autowired
	private MongoTemplate mongoTemplate;

	public long generateSequence(String sequenceName) {
		Query query = new Query(Criteria.where("name").is(sequenceName));
		UpdateDefinition update = new Update().inc("seq", 1);
		FindAndModifyOptions options = new FindAndModifyOptions().returnNew(true).upsert(true);

		DbSequence counter = mongoTemplate.findAndModify(query, update, options, DbSequence.class);
		return counter != null ? counter.getSeq() : 1; // Return the new sequence value
	}
}