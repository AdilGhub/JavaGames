import java.util.Scanner;
public class Simple_Calculator
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number 1 : ");
		double x=sc.nextDouble();
		System.out.println("Enter the number 2 : ");
		double y=sc.nextDouble();
		System.out.println("Enter the operation (+,-,*,/,%): ");
		char opn=sc.next().charAt(0);
		double result;
		switch(opn) {
		    case '+':
		        result=x+y;
		        System.out.println("The Addition is : "+result);
		        break;
		    case '-':
		        result=x-y;
		        System.out.println("The Subtraction is : "+result);
		        break;
		   case '*':
		        result=x*y;
		        System.out.println("The Multiplication is : "+result);
		        break;
		  case '/':
		      if(y!=0){
		        result=x/y;
		        System.out.println("The Division is : "+result);
		        break;
		      }
		      else {
		          System.out.println("Exception: Number can't be divisible by 0");
		          break;
		      }
		  case '%':
		      if(y!=0){
		        result=x%y;
		        System.out.println("The Remainder is : "+result);
		        break;
		      }
		      else {
		      System.out.println("Exception: Number can't be divisible by digit 0");
		      break;
		      }
		   default :
		      System.out.println("Invalid Opreation ");
		}
	}
}
