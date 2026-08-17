package multipleinheritance;

public interface Parentinterface {
void sample();
default void disc() {
	System.out.println("default method");
}
}
