package com.easy.compliance.entity;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import lombok.Data;

@Data
@Document("rule")
public class Rule {

	@MongoId
	private Object id;
	private String name;
	private long ruleId;
	private String targetDataObject;
	private String appId;
	private String buId;
	private String sbuId;
	private String ruleDocLink;
}
