import java.util.Scanner;

public class ScannerAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		//Reading int
		System.out.println("Enter integer type value:");
		int a= sc.nextInt();
		
		//Reading float
		System.out.println("Enter Float type value:");
		float f= sc.nextFloat();
		
		//reading boolean
		System.out.println("Enter Boolean type value:");
		boolean boo= sc.nextBoolean();
		
		//reading string
		System.out.println("Enter String type value:");
		
		sc.nextLine();
		String str= sc.nextLine();
		
		//Printing above variables 
		System.out.println("\n Displaying values: \n integer:"+a+"\n Float:"+f+"\n Boolean:"+boo+"\n String:"+str);
		
		System.out.println("\n Arithmetic operation: "+(a +f));
		
		sc.close();

	}

}