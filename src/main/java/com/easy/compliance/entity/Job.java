package com.easy.compliance.entity;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import lombok.Data;

@Data
@Document("job")
public class Job {

	@MongoId
	private Object id;
	private String name;
	private long jobId;
	private String ruleId;
	private String appId;
	private String buId;
	private String sbuId;
	private String frequency;
	private String expiry; 
	private boolean automatic;
	private boolean readyForExecution;
	private boolean active;
	private String emailList;
}
