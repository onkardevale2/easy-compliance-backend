package com.easy.compliance.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.easy.compliance.entity.Context;
import com.easy.compliance.entity.Job;
import com.easy.compliance.repository.JobRepository;
import com.mongodb.client.result.UpdateResult;

@Service
public class JobServiceImpl {

	@Autowired
	private JobRepository repo;
	
	@Autowired
	private MongoTemplate mongoTemplate;
	
	@Autowired
    private SequenceGeneratorService sequenceGeneratorService;
	
	public List<Job> findAll(){
		
		List<Job> orders = repo.findAll();
		return orders;
	}
	
	public long createJob(Job job) {
		if (job.getId() == null) {
            // Generate and set the ID manually, e.g., using UUID
			job.setId(java.util.UUID.randomUUID().toString());
        }
		job.setJobId(sequenceGeneratorService.generateSequence("job_sequence"));
		Job insert =  mongoTemplate.insert(job, "job");
		return insert.getJobId();
	}
	
}
