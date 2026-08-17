package Encapimp;

public class Encapsulation {

	private int a;
	public int getA() {
		return a;
	}
	public void setA(int a) {
		this.a=a;
	}
	public static void main(String[] args) {
		Encapsulation ei=new Encapsulation();
		ei.setA(10);
		System.out.println(ei.getA());
	}
}
