package model;

public class Employee {
	 private int id;
	    private String name;
	    private String department;
	    private String designation;
	    private double salary;
	    private String salaryBand;

	    // Getters & setters
	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getDepartment() { return department; }
	    public void setDepartment(String department) { this.department = department; }

	    public String getDesignation() { return designation; }
	    public void setDesignation(String designation) { this.designation = designation; }

	    public double getSalary() { return salary; }
	    public void setSalary(double salary) {
	        this.salary = salary;
	    }

	    public String getSalaryBand() { return salaryBand; }
	    public void setSalaryBand(String salaryBand) {
	    	this.salaryBand=salaryBand;
	    }
	    // ✅ Explicit calculation method
	    public void calculateSalaryBand() {
	        if (salary < 30000) {
	            salaryBand = "LOW";
	        }
	        else if (salary <= 70000) {
	            salaryBand = "MEDIUM";
	        }
	        else {
	            salaryBand = "HIGH";
	        }
	    }
	}