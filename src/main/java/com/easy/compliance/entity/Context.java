package com.easy.compliance.entity;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import lombok.Data;

@Data
@Document("context")
public class Context {

	@MongoId
	private Object id;
	private String name;
	private long contextId;
	private String dataSubjetCategory;
	private String appId;
	private String buId;
	private String sbuId;
	private String ruleId;
	private String country;
	private String netsRole;
	private String retentionPeriod;
}
