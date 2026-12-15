package com.practice.demo.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@MappedSuperclass //inheritance in spring doesnt work normally as in java 
//not an acutal table , jsut inheritance mapping(do not make an actual table of this )
@EntityListeners(AuditingEntityListener.class)
public class BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //autoincrement for mysql
	//search for other enums in this for other methods to define ID
	
	//ddl-auto in the application.yml drops the table before creating to ensure no-conflict
	private Long id; //primary key 
	
	
	
	@CreatedDate
	@Column(name="created_at",updatable=false)
	private LocalDateTime createdAt;
	
	@LastModifiedDate
	@Column(name="updated_at")
	private LocalDateTime updatedAt;
	
	@Column(name="deleted_at")
	private LocalDateTime deletedAt;
	
	
	
	
	
	
	
}
