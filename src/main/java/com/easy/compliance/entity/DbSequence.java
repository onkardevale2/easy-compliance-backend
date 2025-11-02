package com.easy.compliance.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "db_sequences")
public class DbSequence {
    @Id
    private String id;
    private String name;
    private long seq;
}