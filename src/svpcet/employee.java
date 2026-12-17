package svpcet;
public class employee {
	String name;
	employee(String name){
		this.name=name;
	}
	void display() {
		System.out.println(name);
	}
	public static void main(String[] args) {
		employee e=new employee("Bhargavi");
		e.display();
		employee e1=new employee("Pranathi");
		e1.display();
		 
	}
	}

