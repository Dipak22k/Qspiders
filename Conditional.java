class Conditional
{
	public static void main(String[] args){
		
		//int a1 = 18;
		//String res = a1>=18?"You're Eligible to Vote":"You'are Child!";
		//System.out.println(res);
		
		char c1 = 'c';
		String Vowel = (c1 == 'a'||c1 =='e'||c1 =='i'||c1 =='o'||c1 =='u')?"the Character you gave is vowel":"It is Not an Vowel";//vowel
		System.out.println(Vowel);
		
		//marks
		float marks = 45;
		String PassorNot = marks>=40?"Your're Pass":"You're Fail";
		System.out.println(PassorNot);
		
		//three numbers
	//	int n1 = 10;
	//	int n2 = 20;
	//	int n3 = 30;
	//	int LargestNum = n1>n2 ? (n1>n3?n1:n3):(n2>n3?n2:n3);
		
			//three numbers
		int n1 = 40;
		int n2 = 20;
		int n3 = 30;
		int SmallestNum = n1<n2 ? (n1<n3?n1:n3):(n2<n3?n2:n3);
		System.out.println(SmallestNum);
		
		
		//smallest of two numbers
	//	int a1 = 50;
	//	int b1 = 80;
		
	//	int SmallestOfTwoNumber = a1<b1 ?a1:(b1<a1?b1:a1);
	//	System.out.println(SmallestOfTwoNumber);
	
//	int num = 0 ;
//	String numr = num>0?"it is positive":
//					num<0?"it is negative":
//						num==0?"it is zero":"it is not zero";
//	System.out.println(numr);
	
	//leap year
	int year = 2028;
	String leapYear = (year%400 == 0)?"it is leap year":
					year%100==0?" not a leap year":
								year%4==0?"it is an leap year":"it is not an leap year";
	
					System.out.println(leapYear);
					
					
	
	//grades
	int mark = 152;
	String grade = mark>=75 && mark<=100 ?"A":
						mark>=60 && mark<=100?"B":
							mark>=40 && mark<=100 ?"C":"Fail";
System.out.println(grade);

//divisible by 3 and 5

int num = 30;//if both conditions are true then the number is divisible by 3 and 5

String result = (num%3==0 && num%5==0 )? "the num is divisibe ":"it is not divisble";
System.out.println(result);


//string comparision
String s1 = "Dipak";
String s2 = "Dipak a";

String s3 = (s1 == s2 && s2 == s1 )? "Both are Equal" : "Not Equal";
System.out.println(s3);
	


//voter 

	int  age = 18;
	String nationality = "Indisafan";
	String voter = (age >=18 && nationality == "Indian")?"Eligible":"Not Eligible";
	System.out.println(voter);
	
	
	
	
	
	}
}