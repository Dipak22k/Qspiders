import java.util.Scanner;
class LoopExample3 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Alphabet Z to A");
		for(char ch = 'Z';ch>='A';ch--){
			System.out.print(ch+" ");
		}
		
		System.out.println("\n");
		System.out.println("Alphabet Aa to Zz");
		
		for(char ch1 ='A',ch2='a';ch1<='Z';ch1++,ch2++){
			System.out.print(ch1+""+ch2+" ");
		}
		System.out.println("\n");
		System.out.println("Alphabet Az to Za");
		for(char ch1='A',ch2='z' ; ch1<='Z' ; ch1++,ch2--){
			
			System.out.print(ch1+""+ch2+" ");
		}
			System.out.println("\n");
		System.out.println("Alphabet A - 65 to Z - 90");
		for(char ch = 'A'; ch<='Z';ch++){
			System.out.print(ch+"-"+(ch+0 )+" ");
		}
		System.out.println("\n");
		System.out.println("Alphabet z - 122 to a - 97");
		for(char ch = 'z'; ch>='a';ch--){
			System.out.print(ch+"-"+(ch+0 )+" ");
		}
		
			System.out.println("\n");
		System.out.println("1-100");
		for(int i = 1 ; i<=100;i++){
			System.out.print(i+" ");
		}
		
			System.out.println("\n");
		System.out.println("100-50");
		for(int i = 100 ; i>=50;i--){
			System.out.print(i+" ");
		}
		
			System.out.println("\n");
		System.out.println("1-100 (ODD)");
		for(int i = 1 ; i<=100;i++){
			if(i%2!=0){
				System.out.print(i+" ");
			}
		}
		//
		
		System.out.println("\n");
		System.out.println("1-100 (Even)");
		for(int i = 1 ; i<=100;i++){
			if(i%2==0){
				System.out.print(i+" ");
			}
		}
		
		//
		
		System.out.println("\n");
		System.out.println("A C F J O U print this ");
		int dist = 1;
		for(char ch = 'A'; ch<='Z';ch+=dist){
		System.out.print(ch+" ");
		dist++;
		}
		System.out.println("\n");
		//user input for the start and end	
		//
		{
		System.out.print("Enter a Start:\n");
		int start =sc.nextInt();
		
		System.out.print("Enter a end:\n");
		int end =sc.nextInt();
		
		for(int i = start ; i<=end ; i++){
			System.out.print(i+" ");
			}	
		}
		
		
		//vowel block
		{
			for(char ch = 'A'; ch<='Z' ; ch++){
				switch(ch){
					case 'a','e','i','o','u','A','E','I','O','U' : {
						System.out.print(ch+" Vowel ");
						break;
					}
					default : {
						System.out.println(ch+" consonent");
					}
				}
			}	
		}
	
	
	
	
	}
		
	
}
