/**
 * 
 */
package com.java8.bestpractises.stream;

import java.time.LocalDate;

/**
 * 
 */
public class Employees {
	String empName;
	int empId;
	Double salary;
	int age;
	String dept;
	LocalDate joinDate;
	String role;
	long phoneNo;
	String email;

	/**
	 * @param empName
	 * @param empId
	 * @param salary
	 * @param age
	 * @param dept
	 * @param joinDate
	 * @param role
	 * @param phoneNo
	 * @param email
	 */
	public Employees(String empName, int empId, Double salary, int age, String dept, LocalDate joinDate, String role,
			long phoneNo, String email) {
		super();
		this.empName = empName;
		this.empId = empId;
		this.salary = salary;
		this.age = age;
		this.dept = dept;
		this.joinDate = joinDate;
		this.role = role;
		this.phoneNo = phoneNo;
		this.email = email;
	}

	/**
	 * @return the empName
	 */
	public String getEmpName() {
		return empName;
	}

	/**
	 * @param empName the empName to set
	 */
	public void setEmpName(String empName) {
		this.empName = empName;
	}

	/**
	 * @return the empId
	 */
	public int getEmpId() {
		return empId;
	}

	/**
	 * @param empId the empId to set
	 */
	public void setEmpId(int empId) {
		this.empId = empId;
	}

	/**
	 * @return the joinDate
	 */
	public LocalDate getJoinDate() {
		return joinDate;
	}

	/**
	 * @param joinDate the joinDate to set
	 */
	public void setJoinDate(LocalDate joinDate) {
		this.joinDate = joinDate;
	}

	/**
	 * @return the salary
	 */
	public Double getSalary() {
		return salary;
	}

	/**
	 * @param salary the salary to set
	 */
	public void setSalary(Double salary) {
		this.salary = salary;
	}

	/**
	 * @return the dept
	 */
	public String getDept() {
		return dept;
	}

	/**
	 * @param dept the dept to set
	 */
	public void setDept(String dept) {
		this.dept = dept;
	}

	/**
	 * @return the age
	 */
	public int getAge() {
		return age;
	}

	/**
	 * @param age the age to set
	 */
	public void setAge(int age) {
		this.age = age;
	}

	/**
	 * @return the role
	 */
	public String getRole() {
		return role;
	}

	/**
	 * @param role the role to set
	 */
	public void setRole(String role) {
		this.role = role;
	}

	/**
	 * @return the phoneNo
	 */
	public long getPhoneNo() {
		return phoneNo;
	}

	/**
	 * @param phoneNo the phoneNo to set
	 */
	public void setPhoneNo(long phoneNo) {
		this.phoneNo = phoneNo;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}

}
