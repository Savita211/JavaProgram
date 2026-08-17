package methodOverriding;

public class MainClass {

	public static void main(String[] args) {
		Child c=new Child();
		c.display();
		//only parent class method accessed
		Parent p=new Child();
		p.display();
		
		Parent p1=new Parent();
		p1.display();
	}
}
