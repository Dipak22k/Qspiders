import java.util.Scanner;
class Scan1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		//name
		System.out.println("Enter your name:");
		String name= sc.nextLine();
		
		
		System.out.println("Enter your Age:");
		byte age = sc.nextByte(); // whenver the data is stored from user it generates carry which cannot read int so the carry keep there and remaining integer value stores
		
		sc.nextLine();//where the carry removes 
		System.out.println("Enter your Loc:");
		String address = sc.nextLine();
		
		
		System.out.println("Enter your YOP:");
		short yop = sc.nextShort();
		
		sc.nextLine();
		
		System.out.println("Enter your College:");
		String clg = sc.nextLine();
		
		
		System.out.println("Enter your Grade:");
		char grade = sc.next().charAt(0);
		
		
		System.out.println("Enter your CGPA:");
		float cgpa = sc.nextFloat();
		
		
		System.out.println("Enter your Phonenumber:");
		long phno = sc.nextLong();
		
		
		System.out.println("Enter your Salary:");
		double sal = sc.nextDouble();
		
		
		System.out.println("Data is true:");
		boolean data = sc.nextBoolean();
		
		System.out.println("name: "+name);
		System.out.println("age: "+age);
		System.out.println("Location: "+address);
		System.out.println("Year of Passing: "+yop);
		System.out.println("College: "+clg);
		System.out.println("Grade: "+grade);
		System.out.println("CGPA: "+cgpa);
		System.out.println("PhoneNumber: "+phno);
		System.out.println("Salary: "+sal);
		System.out.println("Data is True or Not: "+data);
	}
}
