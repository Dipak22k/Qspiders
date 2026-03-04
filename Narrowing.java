class Narrowing 
{
	public static void main(String[] args) 
	{
		byte b1 = (byte) 3142.5050;  // 70 which divides 3142 % 256 = 70 remainder.(which fit in the byte)
	    short s1 =(short) 3142.5050; //3142
	    int i1 = (int) 3142.5050;	//3142
		char c1 =(char) 3142.5050;	//?
		long L1 =(long) 3142.5050;	//3142
		float f1 =(float) 3142.5050; //3142.505															//double to all other datatype 
		double d1 = 3142.5050;	//3142.505
		
							//FLOAT to all other datatype
		
		byte b2 = (byte)100.20f;		//100 fit in the byte then .20 is a lossy coversion	
	    short s2 =(short) 100.20f;		//100
	    int i2 = (int)100.20f;			//100																
		char c2 =(char) 100.20f;		//d
		long L2=(long) 100.20f;			//100
		float f2 =(float) 100.20f;		//100.2
		double d2 = 100.20f;			//100.19999694824219
		
							//LONG to all other datatype
		
		byte b3 = (byte)100000;			//-96 which converts 100000 % 256 = 160 which does not fit in byte then again it makes 160 - 256 = -96 
	    short s3 =(short) 100000;		// -31072
	    int i3 = (int)100000;			//100000																
		char c3 =(char) 100000;			//?
		long L3 =(long) 100000;			//100000
		float f3 =(float) 100000;		//100000.0
		double d3 = 100000;				//100000.0
			
				//INT to all other datatype
			
		byte b4 = (byte)10000;			//16 which converts 1000 % 256 = 16 
	    short s4 =(short) 10000;			//10000															
	    int i4 = (int)10000;				//10000
		char c4 =(char) 10000;			//	?
		long L4 =(long) 10000;			//10000
		float f4 =(float) 10000;			//10000.0
		double d4 = 10000;				//10000.0
			
			//CHAR to all other datatype
			
		byte b5 = (byte)'a';			//97
	    short s5 =(short)'a';			//97															
	    int i5 = (int)'a';				//97
		char c5 =(char) 'a';			//a
		long L5 =(long) 'a';			//97
		float f5 =(float) 'a';			//97.0
		double d5 ='a';					//97.0
			
						//SHORT to all other datatype
				
		byte b6 = (byte)1000;			//-24 which converts 100000 % 256 = 232 which does not fit in byte then again it makes 232 - 256 = -24
	    short s6 =(short) 1000;			//1000
	    int i6 = (int)1000;				//1000															
		char c6 =(char) 1000;			// ?
		long L6 =(long) 1000;			//1000
		float f6 =(float) 1000;			//1000.0
		double d6 = 1000;				//1000.0
		
					//BYTE to all other datatype (completed)
		
		byte b7 = (byte)100;			//100	
	    short s7 =(short) 100;			//100	
	    int i7 = (int)100;				//100														
		char c7 =(char) 100;			//d
		long L7 =(long) 100;			//100
		float f7 =(float) 100;			//100.0
		double d7 = 100;				//100.0
		
		
		
		System.out.println("Narrowing:large to smaller datatype conversion using Typecast operator");
		System.out.println(b7);
		System.out.println(s7);
		System.out.println(c7);
		System.out.println(i7);
		System.out.println(L7);
		System.out.println(f7);
		System.out.println(d7);
		System.out.println("BYTE TO OTHER DATATYPE - COMPLETED ");
		
		
		System.out.println(b6);
		System.out.println(s6);
		System.out.println(c6);
		System.out.println(i6);
		System.out.println(L6);
		System.out.println(f6);
		System.out.println(d6);
		System.out.println("SHORT TO OTHER DATATYPE - COMPLETED ");
		
		
		System.out.println(b5);
		System.out.println(s5);
		System.out.println(c5);
		System.out.println(i5);
		System.out.println(L5);
		System.out.println(f5);
		System.out.println(d5);
		System.out.println("CHAR TO OTHER DATATYPE - COMPLETED ");
		
		
		System.out.println(b4);
		System.out.println(s4);
		System.out.println(c4);
		System.out.println(i4);
		System.out.println(L4);
		System.out.println(f4);
		System.out.println(d4);
		System.out.println("INT TO OTHER DATATYPE - COMPLETED ");
		
		
		System.out.println(b3);
		System.out.println(s3);
		System.out.println(c3);
		System.out.println(i3);
		System.out.println(L3);
		System.out.println(f3);
		System.out.println(d3);
		System.out.println("LONG TO OTHER DATATYPE - COMPLETED ");
		
		
		System.out.println(b2);
		System.out.println(s2);
		System.out.println(c2);
		System.out.println(i2);
		System.out.println(L2);
		System.out.println(f2);
		System.out.println(d2);
		System.out.println("FLOAT TO OTHER DATATYPE - COMPLETED ");
		
		
		System.out.println(b1);
		System.out.println(s1);
		System.out.println(c1);
		System.out.println(i1);
		System.out.println(L1);
		System.out.println(f1);
		System.out.println(d1);
		System.out.println("DOUBLE TO OTHER DATATYPE - COMPLETED ");
		
		
	}
}
//this is called explicit conversion but it warns (lossy conversion that means loss of data) still we you want to do the conversion then it can be done using typcast operator and the value;