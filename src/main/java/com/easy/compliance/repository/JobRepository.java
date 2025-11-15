package com.easy.compliance.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.easy.compliance.entity.Context;
import com.easy.compliance.entity.Job;

@Repository
public interface JobRepository extends MongoRepository<Job, Integer>{

	public List<Job> findAll();
	
	@Query(value = "{id:'?0'}")
	public Job findOrderById(long id);
	
	public Job insert(Context user);
	
	public Job deleteById(long id);
	
}
