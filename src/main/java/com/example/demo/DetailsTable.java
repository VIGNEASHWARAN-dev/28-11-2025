package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="JPA")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetailsTable {
	@Id
	@Column(name="EMPLOYEE_ID")
	private int id;
	
	@Column(name="FIRST_NAME")
	private String name;
	
	@Column(name="SALARY")
	private int salary;
}
