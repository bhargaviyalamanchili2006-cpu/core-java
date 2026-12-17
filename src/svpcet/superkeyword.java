package svpcet;

public class superkeyword {
static class Parent{
	 int number = 1000;
	void display() {
		System.out.println("parent method");
	}
}
static class child extends Parent{
	 int number = 2000;
	void show() {
		System.out.println(super.number);
		System.out.println(number);
		super.display();
	}
}
	public static void main(String[] args) {
		child c = new child();
		c.show();
	}
}
