package recurssion;

public class Factorial {
	static int fact(int n) {
		if(n==0||n==1) { //base condition
			return 1;
		}
		return n*fact(n-1);
		//5*fact(4)=5*4*fact(3)=5*4*3*fact(2)
	}
//base condition 
	public static void main(String[] args) {
		//5!=1*2*3*4*5=120
		System.out.println(fact(5));
	}
}
