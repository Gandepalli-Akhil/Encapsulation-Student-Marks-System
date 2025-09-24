import java.util.Scanner;
class Student{
	private String name;
	private int rollno, maths,science, java,average, total;
	private char grade;
	private String result;
	public void setName(String n){
	if(n!=null && !n.isEmpty())
	name=n;
	else
	System.out.println("INVALID NAME");
	}

	public void setRollNumber(int rno){
	if(rno>0 && rno<=35)
	rollno=rno;
	else
	System.out.println("INVALID ROLL NUMBER");
	}
	
	public int getRollnumber(){
	return rollno;
	}

	public String getName(){
	return name;
	}


	public void setMathsmarks(int mm){
	if(mm>=0 && mm<=100)
	maths=mm;
	else
	System.out.println("INVALID MARKS ENTERED");
	}

	
	public void setSciencemarks(int sm){
	if(sm>=0 && sm<=100)
	science=sm;
	else
	System.out.println("INVALID MARKS ENTERED");
	}
	
	
	public void setJavamarks(int jm){
	if(jm>=0 && jm<=100)
	java=jm;
	else
	System.out.println("INVALID MARKS ENTERED");
	}
	
	public int getMathsmarks(){
	return maths;
	}
	
	
	public int getSciencemarks(){
	return science;
	}
	
	
	public int getJavamarks(){
	return java;
	}
	
	public void setTotal(){
	total=maths+science+java;
	}
	
	public int  getTotal(){
	return total;
	}
	
	public void setAverage(){
	average=total/3;
	}

	public int getAverage(){
	return average;
	}
	
	public void setResult(){
	if(grade=='A' || grade=='B'|| grade=='C'|| grade=='D')
	result="PASS";
	else
	result="FAIL";
	}
	
	public String getResult(){
	return result;
	}
	
	public void setGrade(){
	if(average>=90)
	grade='A';
	else if(average<90 && average>=75)
	grade='B';
	else if(average<75 && average>=50)
	grade='C';
	else if(average<50 && average>=35)
	grade='D';
	else 
	grade='F';
	}
	
	public char  getGrade(){
	return grade;
	}
	
}
public class EncapsulationStudentMarksSystem{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		Student s=new Student();	
		System.out.println("ENTER THE STUDENT DETAILS PLEASE");
	System.out.println("Enter NAME");
	String n=sc.nextLine();
	s.setName(n);
	System.out.println("Enter ROLL NUMBER");
	int rno=sc.nextInt();
	s.setRollNumber(rno);
	System.out.println("Enter Maths MARKS");
	int mm=sc.nextInt();	
	s.setMathsmarks(mm);
	System.out.println("Enter Science MARKS");
	int sm=sc.nextInt();
	s.setSciencemarks(sm);
	System.out.println("Enter JAVA MARKS");
	int jm=sc.nextInt();
	s.setJavamarks(jm);
	s.setTotal();
	s.setAverage();
	s.setGrade();
	s.setResult();
	System.out.println("----------------REPORT CARD-----------------");
	System.out.println("NAME:-"+s.getName());
	System.out.println("ROLL NUMBER:-"+s.getRollnumber());
	System.out.println("MATHS:-"+s.getMathsmarks());
	System.out.println("SCIENCE:-"+s.getSciencemarks());
	System.out.println("JAVA:-"+s.getJavamarks());
	System.out.println("TOTAL:-"+s.getTotal());
	System.out.println("AVERAGE:-"+s.getAverage());
	System.out.println("GRADE:-"+s.getGrade());
	System.out.println("RESULT:-"+s.getResult());
}		
}	
	
	