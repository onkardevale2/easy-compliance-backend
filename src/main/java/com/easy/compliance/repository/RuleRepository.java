package com.easy.compliance.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.easy.compliance.entity.Context;
import com.easy.compliance.entity.Rule;

@Repository
public interface RuleRepository extends MongoRepository<Rule, Integer>{

	public List<Rule> findAll();
	
	@Query(value = "{id:'?0'}")
	public Rule findOrderById(long id);
	
	public Rule insert(Context user);
	
	public Rule deleteById(long id);
	
}
