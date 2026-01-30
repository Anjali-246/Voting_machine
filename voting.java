import java.util.*;
class voting{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int age;
		int x=0;
				int y=0;
				int z=0;
		while(true){				
			System.out.print("Enter age:");
			age=sc.nextInt();
			if(age==-1){
				break;
			}
			else if(age<18){
				System.out.println("Not eligible to vote");
				}
			else {
				System.out.println("1.Party X");
				System.out.println("2.Party Y");
				System.out.println("3.Party Z");
				System.out.println("Elect your vote:");
				int vote=sc.nextInt();
				
				switch(vote){
					case 1:
					x++;
					System.out.println("Vote goes to party X");
					break;
					case 2:
					y++;
					System.out.println("Vote goes to party Y");
					break;
					case 3:
					z++;
					System.out.println("Vote goes to party Z");
					break;
					default:
					System.out.println("Enter valid choice");
	                break;
	         }
		 }
	 }
		 if(x>y && x>z){
			 System.out.println("X wins the elections");
		 }
		 else if(y>x && y>z){
			 System.out.println("Y wins the elections");
		 }
		 else if(z>x && z>y){
			 System.out.println("Z wins the elections");
		 }
		 else{
			 System.out.println("Tie");
		 }
}
}

				
			
