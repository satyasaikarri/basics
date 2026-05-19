package com.nit.student;

public class Student {
     String name="Satya Sai Karri";
     int rollNumber=101;
     int marks1 =98;
     int marks2=90;
     int marks3=95;
     
     public int calculateTotal() {
    	 return marks1+marks2+marks3;
     }
     public void display() {
    	 System.out.println("=====Student Infomation===========");
    	 System.out.println("Student Name\t:"+name);
    	 System.out.println("Student rollNumber\t:"+rollNumber);
    	 System.out.println("Student marks1\t:"+marks1);
    	 System.out.println("Student marks2\t:"+marks2);
    	 System.out.println("Student marks3\t:"+marks3);
     }
     public  double average() {
    	 double averageMarks=calculateTotal()/3;
    	 return averageMarks;
     }
	public static void main(String[] args) {
            Student student1 =new Student();
            student1.display();
           System.out.println("Student Total Marks\t:"+ student1.calculateTotal());
           System.out.println("Student Average Marks\t:"+ student1.average());
        
          
          
                  
            

	}

}
