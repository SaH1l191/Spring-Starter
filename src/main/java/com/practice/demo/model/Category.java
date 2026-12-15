package com.practice.demo.model;

//import java.math.BigDecimal;
 

//import jakarta.persistence.Column;
import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "categories") 
@SQLDelete(sql="UPDATE categories SET deleted_at = CURRENT_TIMESTAMP where id=?")
@SQLRestriction("deleted_at is NULL")
public class Category extends BaseEntity {
	
	private String name;

}
