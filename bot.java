class bot 
{
	
			int botChoice = 0;
	public static void main(String[] args) 
	{
			for(int i=1;i<=100;i++){
			
				int botChoice = (int)(Math.random()*10);
				System.out.println(botChoice);
				if(botChoice >=1  && botChoice <=3){
					break;
				}
			}
			
	}
}
