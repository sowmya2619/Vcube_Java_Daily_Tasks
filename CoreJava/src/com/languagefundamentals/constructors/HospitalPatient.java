package com.languagefundamentals.constructors;
/*
 * 6. Hospital Patient Management
Create a parent class Person and child class Patient.
- Person: Name, Age, Gender.
- Patient: Patient ID, Disease, Consultation Fee.
- Create overloaded constructors.
- Pass personal information through super().
- Create a constructor that initializes only patient ID and name 
while assigning defaults to other fields.
 */
public class HospitalPatient {
	public static void main(String args[]) {
		Patient o1=new Patient();
		o1.patientDetails();
	}

}
class Person {
	String Name;
	Integer Age;
	String Gender;
	Person(String Name,Integer Age,String Gender){
		this.Name=Name;
		this.Age=Age;
		this.Gender=Gender;
	}
	Person(String Name){
		this("Anand",22,"Male");
	}
}
class Patient extends Person{
	Integer PatientId;
	String Disease;
	Double ConsultationFee;
	Patient(){
		super("akon",20,"Female");
	}
	Patient(Integer PatientId){
		super("bkon");
	}
	void patientDetails() {
		System.out.println("PatientId :"+PatientId);
		System.out.println("PatientName :"+Name);
		System.out.println("Patient Age :"+Age);
		System.out.println("Patient Gender :"+Gender);
		System.out.println("Patient Disease :"+Disease);
		System.out.println("Consultation Fee :"+ConsultationFee);
	}
}
