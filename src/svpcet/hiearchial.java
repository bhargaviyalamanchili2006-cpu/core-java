package svpcet;

public class hiearchial {
 static class Animal{
	void run() {
		System.out.println("running");
	}
}
 static class Dog extends Animal{
	 void eat() {
		 System.out.println("eating");
	}
}
 static class cat extends Dog{
	void sleep() {
		System.out.println("sleeping");
	}
 }
 public static void main(String[] args) {
	 cat C = new cat();
	 C.run();
		 Dog d = new Dog();
	 d.eat();
 }
}