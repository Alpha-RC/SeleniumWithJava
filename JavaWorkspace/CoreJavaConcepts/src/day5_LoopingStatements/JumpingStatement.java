package day5_LoopingStatements;

public class JumpingStatement {

	public static void main(String[] args) {
//		Jumping statement
		
//		break statement
		
		for(int i=1;i<=10;i++) 
		{
			if(i==5)
			{
				break;
			}
			System.out.println(i);
		}
		

//		continue statement
		for(int i=1;i<=10;i++) 
		{
			if(i==3 || i==5 || i==7)
			{
				continue;
			}
			System.out.println(i);
		}
	}

}
