import java.util.Scanner;
class LoopExample123 
{
	public static void main(String[] args) 
	{
	//	int esum = 0;
	//	int osum = 0;
	Scanner sc = new Scanner (System.in);
	//	System.out.print("Enter a num: \n");
	//	int num = sc.nextInt();
		
	//	for(int i = num; i>0 ; i=i/10){
		//	int ld = i%10;
		//	if(i%2==0)esum+=ld;
		//	else osum+=ld;
		//}
		//	System.out.println("The sum of digits is (Even) :"+esum);
		//	System.out.println("The sum of digits is (Odd) :"+osum);
			
			
		int len = 0;
		System.out.print("Enter a num: \n");
		int num = sc.nextInt();
		for(int i = num ; i >0 ; i/=10){
			len++;
		}	
		int div = 1;
		for(int i =1 ; i<=len;i++){
			div*=10;
			
		}
		int sum = 0;
		for(int i = num ; i!=0;i%=div){
			div/=10;
			int fd = i/div;
			System.out.print(fd+" ");
		
		}
		
	}
}
