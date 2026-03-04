import java.util.Scanner;
class LoopExample2
{
	public static void main(String[] args) 
	{
		
	//	for (char ch = 'A';ch<='Z' ;ch++ ){
	//		System.out.print(ch+" - "+(ch+0)+" ");
	//	}
		
		
		
		//1-100(even or odd)
	//	for(int i = 1 ; i<=100;i++)
	//	{
	//		if(i%2==0){
	//			System.out.print(i+" ");
	//		}
	
	for (char ch = 'A';ch<='Z';ch++)
	{
	//	if(ch == 'A' || ch == 'C' || ch =='F' || ch =='J' || ch =='O' || ch =='U'){
	//		System.out.print(ch+" ");
	//	}
	switch(ch){
		case 'A','C','F','J','O','U': {
			System.out.println(ch+" ");
		}
		
		
	}
	}
		
	}
}
