package svpcet;

public class multiinheritance {
static class A{
	void run() {
		System.out.println("running");
	}
}
static class B extends  A{
	void stop() {
		System.out.println("stopped");
	}
}
static  class C extends  B{
	void dance() {
		System.out.println("dancing");
	}
	}
public static void main(String[] args) {
	C c = new C();
	c.run();
	c.stop();
	c.dance();
}
}
