package com.easy.compliance.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.easy.compliance.entity.Context;

@Repository
public interface ContextRepository extends MongoRepository<Context, Integer>{

	public List<Context> findAll();
	
	@Query(value = "{id:'?0'}")
	public Context findOrderById(long id);
	
	public Context insert(Context user);
	
	public Context deleteById(long id);
	
}
