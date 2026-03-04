class Compound1 
{
	public static void main(String[] args) 
	{
	//	int a = 10;
	//	a+=5;//15 increased by 5
	//	a-=3;//12 Decreased by 3
	//	a*=2; // 24 multiplied by 2 
	//	System.out.println(a);
		
		//int x = 20;
		//x/=4; // 5 is divided by 4/20 = 5;
		//x+=6;//11 then it is increased by 6
		//x%=5;//store the remainder when it is divided by 5 : 1
		//System.out.println(x);
		
		//two variables
		//int p = 7 , q=3;
		//p+=q;//10 increased by q
		//q*=p; // is multplied by the new value of p 
		//System.out.println(q);
			
			//	LEVEL 2 : INTERMEDIATE
	int a = 5,b=2;
		a+=3*b; // 11 a is increased by three times b 
		b -= a/4; //b is decreased by one-fourth of a
	System.out.println(b);
	
	
	int x = 8 , y = 5 ;
	x*=(y+2);
	System.out.println(x);
	y+=x/4;
	System.out.println(y);
	
	
	int p = 5 , q = 2;
	p+= q++;
	q-=p++/4;
	System.out.println(p);
	System.out.println(q);
	System.out.println(a > 3 && b++ >0);
	}
}