import java.util.Scanner;
class MAR17_PRIME_NUMBER 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");;
		int num = sc.nextInt();
		
		
	//	
	//	while(den<num){
	//		
	//		if(num%den ==0 ) {
	//			break;
	//		}
	//	}
	//	if(den == num ){
	//		System.out.println("it is an Prime number");
	//	}
	//	else {
	//		System.out.println("Not a prime number");
	//	}
	
	
	//method 2 
	//	int i;
	//	for( i = 2 ; i<num;i++){
	//		if(i%num ==0){
	//			break;
	//		}
	//		
	//	}
	//	if(i == num){
	//		System.out.println("it is an Prime number");
	//	}
	//	else {
	//		System.out.println(" not an Prime number");
	//	}
	
	
	
	//......METHOD 3 ......//
	int den = 2;
	while(den <= (num/2)){
		if(num%den ==0){
			break;
		}
		den++;
	}
	if(den > (num/2)){
		System.out.println("it is an Prime number");
	}
	else {
		System.out.println("Not an Prime number");
	}
	}
}
