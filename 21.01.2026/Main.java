class Vehicle {
      String color;
      double price;
      int weight;

     // constructor
	Vehicle(){
	System.out.println("No Args Constructor is running");
}

	//All args Constructor
	Vehicle(String color, double price, int weight){
		this.color=color;
		this.price=price;
		this.weight=weight;
		System.out.println("Inside Args Constructor is running");
}
	//2 args Constructor
	Vehicle(String color, double price){
		this.color=color;
		this.price=price;
		System.out.println("Inside 2 Args Constructor is running");
}
	//Constructor Chaining
	Vehicle(String color, double price, int weight){
		this(color, price);
		this.weight = weight;
		System.out.println("Inside constructor chaining");
	}
	//copy constructor
	Vehicle(Vehicle b){
 	this.color=b.color;
	this.price=b.price;
	this.weight=b.weight;
}

 void drive(){
            System.out.println("drive vehicle");
}
}

public class Main{
           public static void main(String args[]){
           Vehicle v=new Vehicle("Red",45000.0, 200000);
    	Vehicle v2=new Vehicle(v);
	System.out.println("***************Members of v**********");
	System.out.println(v.color);
	System.out.println(v.price);
	System.out.println(v.weight);
	System.out.println("***************Members of v2**********");
	System.out.println(v2.color);
	System.out.println(v2.price);
	System.out.println(v2.weight);
}
}