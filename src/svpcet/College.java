package svpcet;


public class College {
	String name;
	int rollno;
	College(String name,int rollno){
	this.name=name;
	this.rollno=rollno;
	}
	void display(){
	System.out.println(name);	
	System.out.println(rollno);
	}
	public static void main(String[] args) {
		College c = new College("Narayana");
		c.display();
		College c1 = new College("SVPCET");
		c1.display();
	}
	}
