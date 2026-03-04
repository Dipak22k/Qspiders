class Widening 
{
	public static void main(String[] args) 
	{
		byte b1 = 100; 
		short s1 = 100;
		char c1 = 100;				//byte to all other datatype (completed-no error)
		int i1 = 100;
		long L1 = 100;
		float f1 = 100;
		double d1 = 100;
		
		//byte b2 = 1000; 
		short s2 = 1000;				//short to all other datatype (LOSSY CONVERSION - INT TO BYTE(B2))
		char c2 = 1000;
		int i2 = 1000;
		long L2 = 1000;
		float f2 = 1000;
		double d2= 1000;
		
		//byte b3 = 10000; 
		short s3 = 10000;				//int to all other datatype  (LOSSY CONVERSION - INT TO BYTE(B3))
		char c3 = 10000;
		int i3 = 10000;
		long L3 = 10000;
		float f3 = 10000;
		double d3 = 10000;
		
		//byte b4 = 1_000_00;				//long to all other datatype (LOSSY CONVERSION - INT TO BYTE(B4)) , (LOSSY CONVERSION - INT TO SHORT(S4)) , (LOSSY CONVERSION - INT TO CHAR (C4))
		//short s4 = 1_000_00;
		//char c4 = 100000;
		int i4 = 100000;
		long L4 = 100000;
		float f4 = 100000;
		double d4 = 100000;
		
		byte b5 = 'A'; 
		short s5 = 'A';			//char to all other datatype --A -> 65 (Completed)
		char c5 = 'A';
		int i5 = 'A';
		long L5 = 'A';
		float f5 = 'A';
		double d5 = 'A';
		
	//	byte b6 = 123.456f; 
	//	short s6 = 123.456f;
	//	char c6 = 123.456f;			//float to all other datatype	(LOSSY CONVERSION TO ALL EXCEPT DOUBLE& FLOAT ) - 1 COMPLETED
	//	int i6 = 123.456f;
	//	long L6 = 123.456f;
		float f6 = 123.456f;
		double d6 = 123.456f;
		
	//	byte b7 = 10000; 
	//	short s7 = 100;
	//	char c7 = 100;			//double to all other datatype	(LOSSY CONVERSION TO ALL EXCEPT DOUBLE) - 1 COMPLETED
	//	int i7 = 100;
	//	long L7 = 100;
	//	float f7 = 12344.4568;
		double d7 = 12344.4568;
		
			
		System.out.println("Widening:Smaller to Larger datatype conversion ");
	//	System.out.println(b2);
		System.out.println(s2);
		System.out.println(c2);
		System.out.println(i2);
		System.out.println(L2);
		System.out.println(f2);
		System.out.println(d2);
		System.out.println("Conversion : Short to other Datatypes");
		
		
			
		//System.out.println(b3);
		System.out.println(s3);
		System.out.println(c3); //?
		System.out.println(i3); //10000 
		System.out.println(L3); //10000
		System.out.println(f3);	//10000.0
		System.out.println(d3);	//10000.0
		System.out.println("Conversion : int to other Datatypes");
		
		//System.out.println(b3);
	//	System.out.println(s4);
	//	System.out.println(c4); 
		System.out.println(i4); //100000 
		System.out.println(L4); //100000
		System.out.println(f4);	//100000.0
		System.out.println(d4);	//100000.0
		System.out.println("Conversion : long to other Datatypes");
		
		System.out.println(b5);	//65
		System.out.println(s5);	//65
		System.out.println(c5); //A
		System.out.println(i5); //100000 
		System.out.println(L5); //65
		System.out.println(f5);	//65.0
		System.out.println(d5);	//65.0
		System.out.println("Conversion : char to other Datatypes");
		
		
	//	System.out.println(b6);	
	//	System.out.println(s6);	
	//	System.out.println(c6); 
	//	System.out.println(i6);  
	//	System.out.println(L6); 
		System.out.println(f6);	//123.456
		System.out.println(d6);	//123.45600128173828
		System.out.println("Conversion : float to other Datatypes");
		
		//	System.out.println(b6);	
	//	System.out.println(s6);	
	//	System.out.println(c6); 
	//	System.out.println(i6);  
	//	System.out.println(L6); 
	//	System.out.println(f6);	//123.456
		System.out.println(d6);	//123.45600128173828
		System.out.println("Conversion : double to other Datatypes");
		
	}
}
//this is an implicit conversion where the conversion can happen itself compiler does it (there is no loss of data can be done in these conversion)