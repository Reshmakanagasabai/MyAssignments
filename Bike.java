package week1.day1;

class Car{
	public void applyBreak(){
		System.out.println("Break Applied");
	}
	public void soundHorn(){
		System.out.println("Horn Sounded");
	}
	
	
		
	}

public class Bike {
	public void applyBreak(){
		System.out.println("Break Applied");
	}
	public void soundHorn(){
		System.out.println("Horn Sounded");
	}
	
	public static void main(String[] args) {
		Car Obj= new Car();
		Bike obj1=new Bike();
		Obj.applyBreak();
		Obj.soundHorn();
		obj1.applyBreak();
		obj1.soundHorn();
		System.out.println("Car object created");
		System.out.println("Bike object created");
}
}


