import java.util.Scanner;
public class Number_Guessing_Game
{
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		int myNumber=(int)(Math.random()*100);
		int userNumber=0;
		do{
		    System.out.println("guess my number (1-100)");
		    userNumber=Sc.nextInt();
		    if (userNumber==myNumber){
		        System.out.println("YAYYY...CORRECT NUMBER!!!");
		        break;
		    } 
		    else if(userNumber>myNumber){
		        System.out.println("your number is too large");
		    }
		    else{
		        System.out.println("your number is too small");
		    }
		}
		while(userNumber>0);
		System.out.print("my number was: ");
		System.out.println(myNumber);
	}
}
