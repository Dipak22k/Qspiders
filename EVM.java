import java.util.Scanner;
class EVM 
{
	static int bjp,ncp,mns,cong,aap,ss,nota;
	
	public static void main(String[] args) 
	{
		//user inpt for the population
		System.out.println("Enter the population:");
		int pop = new Scanner (System.in).nextInt();
	for(int i = 1 ; i<=pop ; i++){
		System.out.print("\n*****W E L C O M E TO V I R T U A L (E V M)*********\n");
		//choices
		System.out.println("1.BJP \n2.CONG\n3.NCP\n4.AAP\n5.SS\n6.NOTA");
		System.out.print("Enter your response:");
		String resp = new Scanner(System.in).next().toUpperCase();
		
		switch(resp){
			case "BJP":{
					System.out.println("YOU VOTED FOR THE BJP");
					bjp++;
					break;
				}
			case "NCP":{
					System.out.println("YOU VOTED FOR THE NCP");
					ncp++;
					break;
				}
			case "CONG":{
					System.out.println("YOU VOTED FOR THE CONG");
					cong++;
					break;
				}
			case "MNS":{
					System.out.println("YOU VOTED FOR THE MNS");
					mns++;
					break;
				}
			case "AAP":{
					System.out.println("YOU VOTED FOR THE AAP");
					aap++;
					break;
				}
			case "SS":{
					System.out.println("YOU VOTED FOR THE SS");
					ss++;
					break;
				}
			case "NOTA":{
					System.out.println("YOU VOTED FOR THE NOTA");
					nota++;
					break;
				}
			default : {
				System.out.println("INVALID RESPONSE!");
				break;
			}
		}
	}
		
		if(bjp>=ncp && bjp>=cong && bjp >= mns && bjp >= aap && bjp >=nota){
			System.out.println("BJP HAS WON THE ELECTIONS BY "+bjp+" VOTES");
		}
		else if(ncp>=bjp && ncp>=cong && ncp >= mns && ncp >= aap && ncp >=nota){
			System.out.println("NCP HAS WON THE ELECTIONS BY "+ncp+" VOTES");
		}
		else if(cong>=bjp && cong>=ncp && cong >= mns && cong >= aap && cong >=nota){
			System.out.println("CONG HAS WON THE ELECTIONS BY "+cong+" VOTES");
		}
		else if(mns>=bjp && mns>=ncp && mns >= cong && mns >= aap && mns >=nota){
			System.out.println("MNS HAS WON THE ELECTIONS BY "+mns+" VOTES");
		}
		else if(aap>=bjp && aap>=ncp && aap >= mns && aap >= aap && aap >=nota){
			System.out.println("AAP HAS WON THE ELECTIONS BY "+aap+" VOTES");
		}
		else if(nota>=bjp && nota>=ncp && nota >= mns && nota >= aap && nota >=aap){
			System.out.println("NOTA HAS WON THE ELECTIONS BY "+nota+" VOTES");
		}
		else {
			System.out.println("INVALID RESPONSE");
		}
			}
		
	
}
