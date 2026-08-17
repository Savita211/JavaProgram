package scenarioBased;

import java.util.Scanner;

public class StudentsMark {

	
	


public void details(int s1, int s2, int s3, int s4, int s5) {
	int total=s1+s2+s3+s4+s5;
	int avg=total/5;
	String PorF;
	char grade;
	if(avg>=50) {
		PorF="Pass";
		if(avg>=90) {
			grade='A';
		}
		else if(avg>=80){
			grade='B';
		}
		else if(avg>=70){
			grade='C';
		}
		else {
			grade='D';
		}
	}
	else {
		PorF="Fail";
		grade='U';
	}
	System.out.println("Total="+total);
	System.out.println("Average="+avg);
	System.out.println("Pass or Fail="+PorF);
	System.out.println("Grade="+grade);
}


public static void main(String[] args) {
	StudentsMark sm=new StudentsMark();
	Scanner sc=new Scanner(System.in);
	for(int i=0;i<10;i++) {
		System.out.println("Enter students Marks");
		int s1=sc.nextInt();
		int s2=sc.nextInt();
		int s3=sc.nextInt();
		int s4=sc.nextInt();
		int s5=sc.nextInt();
		sm.details(s1, s2, s3, s4, s5);
    }

    sc.close();
}
}