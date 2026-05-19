package com.nit.employee;

public class Employee {

	 String empName="Satya Sai Karri";
	 int empId=101;
	 double salary=80000;
	 double bonusAmount;
	 
	 public double bonus(int percentage) {
		bonusAmount=(salary*percentage)/100;		 
		 return bonusAmount;
	 }
	 public double totalSalary() {
		 return salary+bonusAmount;
	 }

	public static void main(String[] args) {
		
		Employee emp1 =new Employee();
	System.out.println("Employee Bonus\t:"+emp1.bonus(10));
	System.out.println("Employee Total Salary\t:"+emp1.totalSalary());
		


	}

}
