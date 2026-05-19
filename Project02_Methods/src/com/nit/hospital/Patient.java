package com.nit.hospital;

public class Patient {
	
	String patientName;
	String patientDiesease;
	int patientAge;
	
	public  Patient(String patientName,String patientDiesease,int patientAge) {
		this.patientName=patientName;
		this.patientDiesease=patientDiesease;
		this.patientAge=patientAge;
		
	}
public void patientInfomation() {
	System.out.println("===========Patient Information=========");
	System.out.println("Patient Name\t:"+patientName);
	System.out.println("Patient Diesease\t:"+patientDiesease);
	System.out.println("Patient Age\t:"+patientAge);
}

	public static void main(String[] args) {
		
		Patient patient1 =new Patient("patientA","fever",25);
		patient1.patientInfomation();
		Patient patient2=new Patient("patientB","Cough",26);
		patient2.patientInfomation();
		

	}

}
