class Multiplication 
{
	public static void main(String[] args) 
	{
		byte b1 = 20;  //when you try to get the answers in the byte is not possible due to user perspective where compliler throws the lossy conversion int to byte 
		byte b2 = 10;
		
		short s1 = 200;		 //when you try to get the answers in the byte is not possible due to user perspective where compliler throws the lossy conversion int to short 
		short s2 = 100;
		
		
		char c1 = 'a';	//it will convert into int num from ASCII due to conversion of two characters of addition is not possible says lossy conversion int to char
		char c2 = 'c';
		
		int i1 = 2000;   //when you try to get the answers in the byte is not possible due to user perspective where compliler throws the lossy conversion int to byte 
		int i2 = 1000;
		
		long L1 = 20000l;  //when you try to get the answers in the byte is not possible due to user perspective where compliler throws the lossy conversion long to int
		long L2 = 10000l;
		
		float f1 = 2.2f;				//f  - which  define the number is the float otherwise it takes as the double
		float f2 = 1.1f;
		
		double d1 = 2.2;	
		double d2 = 1.1;
		
		
		//int ans = b1*b2; 
		//int ans = c1*c2;
		//int ans = s1*s2;
		//int ans = i1*i2;
		//long ans = L1*L2;
		//float ans = f1*f2;
		//double ans = d1*d2;
		
		System.out.println(ans);
	}
}
