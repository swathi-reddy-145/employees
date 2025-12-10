package com.kodnest.employees;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name = "employee")
public class employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String name;
    int salary;
    String email;
	/**
	 * 
	 */
 
	public employee() {
		// TODO Auto-generated constructor stub
	}
	/**
	 * @param name
	 * @param salary
	 * @param email
	 */
	/**
	 * @param id
	 * @param name
	 * @param salary
	 * @param email
	 */
	public employee(int id, String name, int salary, String email) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.email = email;
	}
	/**
	 * @param name
	 * @param salary
	 * @param email
	 */
	public employee(String name, int salary, String email) {
		super();
		this.name = name;
		this.salary = salary;
		this.email = email;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "employee [id=" + id + ", name=" + name + ", salary=" + salary + ", email=" + email + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(email, id, name, salary);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		employee other = (employee) obj;
		return Objects.equals(email, other.email) && id == other.id && Objects.equals(name, other.name)
				&& salary == other.salary;
	}
	
	
    
    
}