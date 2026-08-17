package exception;

public class ThrowThrowsException {
 void CheckAge(int age) throws Exception{
	 if(age<18) {
		 throw new Exception("age must be >18");
	 }
	 System.out.println("eligible to vote");
 }
 public static void main(String[] args) {
	 ThrowThrowsException t=new ThrowThrowsException();
	 try {
		 t.CheckAge(13);
	 }catch(Exception e) {
		 System.out.println("Exception occured"+e);
	 }
 }
}
