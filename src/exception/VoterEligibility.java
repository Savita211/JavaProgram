package exception;

public class VoterEligibility {

	void CheckAge(int age) throws InvalidException{
		 if(age<18) {
			 throw new InvalidException("age must be >18");
		 }
		 System.out.println("eligible to vote");
	 }
	 public static void main(String[] args) {
		 VoterEligibility t=new VoterEligibility();
		 try {
			 t.CheckAge(13);
		 }catch(InvalidException e) {
			 System.out.println("Exception occured"+e);
		 }
}
}