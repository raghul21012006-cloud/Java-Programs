Problem statement
Develop a Java-based Student Result Management System using Object-Oriented Programming (OOP) concepts.
Create an abstract class Student to store common student details such as roll number and student name.
Implement a child class UGStudent that inherits from the abstract class and overrides the calculateGrade() method
to calculate the total marks, average, and grade based on the student's performance. The program demonstrates
the concepts of abstraction, inheritance, method overriding, constructors, objects, and grade calculation in Java.

output

package Raghul;
import java.util.*;
abstract class StudentStudent
{
	
	int rollnumber;
	String stun;
	int average;
	StudentStudent(int rollnumber,String stun)
	  {
		  this.stun= stun;
		  this.rollnumber=rollnumber;	  
	  }
	
	  abstract  void calculateGrade();
	
	   void display()
	   {
		   
		   System.out.println("rollnumberm  :" + rollnumber);
		   System.out.println("stun :" + stun);
		  
		   
	 }
}
class UGStudent extends StudentStudent
{
	  int m1,m2,m3;
	  
	UGStudent(int rollnumber,String stun,int m1,int m2,int m3)
	{
		super(rollnumber,stun);
		this.m1=m1;
		this.m2=m2;
		this.m3=m3;	
	}
	    
	  @Override
	     void calculateGrade()
	  {
		  int Total=m1+m2+m3;
		    int average=(Total/3);
		  if(average>=90)
		  {
			  System.out.println("A");
		  }
		  else if(average>=75)
		  {
			  System.out.println("B");
		  }
		  else if(average>=50)
		  {
			  System.out.println("C");
		  }  
		  else
		  {
			  System.out.println("FAIL");
		  }
		 
		  {
			  display();
			  System.out.println("Total :" + Total);
			  System.out.println("Average :" +average);
		  }
	  }
	
}

public class OOPSP2 {

	public static void main(String[] args) {
		UGStudent u=new UGStudent(59,"Raghul",75,80,90);
		u.calculateGrade();
	

	}

}
output
B
rollnumberm  :59
stun :Raghul
Total :245
Average :81
